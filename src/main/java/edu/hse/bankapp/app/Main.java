package edu.hse.bankapp.app;

import edu.hse.bankapp.command.AddOperationCommand;
import edu.hse.bankapp.command.CreateAccountCommand;
import edu.hse.bankapp.command.CreateCategoryCommand;
import edu.hse.bankapp.command.ExportDataCommand;
import edu.hse.bankapp.command.ImportDataCommand;
import edu.hse.bankapp.command.RecalculateBalanceCommand;
import edu.hse.bankapp.decorator.TimedCommandDecorator;
import edu.hse.bankapp.di.AppContainer;
import edu.hse.bankapp.domain.BankAccount;
import edu.hse.bankapp.domain.Category;
import edu.hse.bankapp.domain.Operation;
import edu.hse.bankapp.domain.OperationType;
import edu.hse.bankapp.export.CsvExportVisitor;
import edu.hse.bankapp.export.JsonExportVisitor;
import edu.hse.bankapp.export.YamlExportVisitor;
import edu.hse.bankapp.facade.AnalyticsFacade;
import edu.hse.bankapp.facade.BankAccountFacade;
import edu.hse.bankapp.facade.CategoryFacade;
import edu.hse.bankapp.facade.OperationFacade;
import edu.hse.bankapp.factory.DomainFactory;
import edu.hse.bankapp.importer.CsvImportTemplate;
import edu.hse.bankapp.importer.JsonImportTemplate;
import edu.hse.bankapp.importer.YamlImportTemplate;
import edu.hse.bankapp.repository.CachingRepositoryProxy;
import edu.hse.bankapp.repository.InMemoryRepository;
import edu.hse.bankapp.repository.Repository;
import edu.hse.bankapp.service.AnalyticsService;
import edu.hse.bankapp.service.BalanceRecalculator;
import edu.hse.bankapp.service.BankAccountService;
import edu.hse.bankapp.service.CategoryService;
import edu.hse.bankapp.service.ExportService;
import edu.hse.bankapp.service.ImportService;
import edu.hse.bankapp.service.OperationService;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        AppContainer container = new AppContainer();
        configure(container);

        BankAccountFacade accountFacade = container.resolve(BankAccountFacade.class);
        CategoryFacade categoryFacade = container.resolve(CategoryFacade.class);
        OperationFacade operationFacade = container.resolve(OperationFacade.class);
        AnalyticsFacade analyticsFacade = container.resolve(AnalyticsFacade.class);
        BalanceRecalculator recalculator = container.resolve(BalanceRecalculator.class);
        ExportService exportService = container.resolve(ExportService.class);
        ImportService importService = container.resolve(ImportService.class);

        CreateAccountCommand createAccount = new CreateAccountCommand(accountFacade, "Основной счет", BigDecimal.ZERO);
        TimedCommandDecorator timedCreateAccount = new TimedCommandDecorator(createAccount);
        timedCreateAccount.execute();
        BankAccount account = createAccount.getCreated();
        System.out.println("Создан счет: " + account.getName() + ", время " + timedCreateAccount.getDurationMs() + " мс");

        CreateCategoryCommand incomeCategory = new CreateCategoryCommand(categoryFacade, OperationType.INCOME, "Зарплата");
        CreateCategoryCommand expenseCategory = new CreateCategoryCommand(categoryFacade, OperationType.EXPENSE, "Кафе");
        incomeCategory.execute();
        expenseCategory.execute();
        Category salary = incomeCategory.getCreated();
        Category cafe = expenseCategory.getCreated();

        AddOperationCommand addIncome = new AddOperationCommand(operationFacade, OperationType.INCOME, account.getId(),
                salary.getId(), new BigDecimal("120000"), LocalDate.now().minusDays(2), "Оклад");
        AddOperationCommand addExpense = new AddOperationCommand(operationFacade, OperationType.EXPENSE, account.getId(),
                cafe.getId(), new BigDecimal("1500"), LocalDate.now().minusDays(1), "Кофе");

        TimedCommandDecorator timedIncome = new TimedCommandDecorator(addIncome);
        TimedCommandDecorator timedExpense = new TimedCommandDecorator(addExpense);
        timedIncome.execute();
        timedExpense.execute();

        System.out.println("Доход добавлен за " + timedIncome.getDurationMs() + " мс");
        System.out.println("Расход добавлен за " + timedExpense.getDurationMs() + " мс");

        System.out.println("Баланс после операций: " + accountFacade.getAccount(account.getId()).orElseThrow().getBalance());

        Map<String, BigDecimal> grouped = analyticsFacade.groupByCategory(LocalDate.now().minusDays(7), LocalDate.now());
        grouped.forEach((category, amount) -> System.out.println("Категория " + category + ": " + amount));

        BigDecimal net = analyticsFacade.incomeExpenseDifference(LocalDate.now().minusDays(7), LocalDate.now());
        System.out.println("Разница доходов и расходов: " + net);

        Path jsonPath = Path.of("export.json");
        Path csvPath = Path.of("export.csv");
        Path yamlPath = Path.of("export.yaml");
        new ExportDataCommand(exportService, new JsonExportVisitor(), jsonPath).execute();
        new ExportDataCommand(exportService, new CsvExportVisitor(), csvPath).execute();
        new ExportDataCommand(exportService, new YamlExportVisitor(), yamlPath).execute();
        System.out.println("Экспорт завершен: " + jsonPath + ", " + csvPath + ", " + yamlPath);

        new RecalculateBalanceCommand(recalculator, account.getId()).execute();
        System.out.println("Баланс пересчитан: " + accountFacade.getAccount(account.getId()).orElseThrow().getBalance());

        demoImport(jsonPath, csvPath, yamlPath);
    }

    private static void demoImport(Path jsonPath, Path csvPath, Path yamlPath) {
        Repository<BankAccount> accountRepository = new InMemoryRepository<>(BankAccount::getId);
        Repository<Category> categoryRepository = new InMemoryRepository<>(Category::getId);
        Repository<Operation> operationRepository = new InMemoryRepository<>(Operation::getId);
        ImportService importService = new ImportService(accountRepository, categoryRepository, operationRepository);

        new ImportDataCommand(importService, new JsonImportTemplate(), jsonPath).execute();
        new ImportDataCommand(importService, new CsvImportTemplate(), csvPath).execute();
        new ImportDataCommand(importService, new YamlImportTemplate(), yamlPath).execute();

        System.out.println("Импортировано счетов: " + accountRepository.findAll().size());
        System.out.println("Импортировано категорий: " + categoryRepository.findAll().size());
        System.out.println("Импортировано операций: " + operationRepository.findAll().size());
    }

    private static void configure(AppContainer container) {
        DomainFactory factory = new DomainFactory();

        Repository<BankAccount> accountRepository =
                new CachingRepositoryProxy<>(new InMemoryRepository<>(BankAccount::getId), BankAccount::getId);
        Repository<Category> categoryRepository =
                new CachingRepositoryProxy<>(new InMemoryRepository<>(Category::getId), Category::getId);
        Repository<Operation> operationRepository =
                new CachingRepositoryProxy<>(new InMemoryRepository<>(Operation::getId), Operation::getId);

        BankAccountService accountService = new BankAccountService(accountRepository, factory);
        CategoryService categoryService = new CategoryService(categoryRepository, factory);
        OperationService operationService = new OperationService(operationRepository, accountRepository, categoryRepository, factory);
        AnalyticsService analyticsService = new AnalyticsService(operationRepository, categoryRepository);
        BalanceRecalculator recalculator = new BalanceRecalculator(accountRepository, operationRepository);
        ExportService exportService = new ExportService(accountRepository, categoryRepository, operationRepository);
        ImportService importService = new ImportService(accountRepository, categoryRepository, operationRepository);

        container.register(BankAccountFacade.class, () -> new BankAccountFacade(accountService));
        container.register(CategoryFacade.class, () -> new CategoryFacade(categoryService));
        container.register(OperationFacade.class, () -> new OperationFacade(operationService));
        container.register(AnalyticsFacade.class, () -> new AnalyticsFacade(analyticsService));
        container.register(BalanceRecalculator.class, () -> recalculator);
        container.register(ExportService.class, () -> exportService);
        container.register(ImportService.class, () -> importService);
    }
}
