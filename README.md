# Конструирование программного обеспечения — Домашняя работа №2

## Идея решения
Проект реализует модуль «Учет финансов» для ВШЭ‑Банка в виде консольного приложения на Java. Поддерживаются:

- создание/редактирование/удаление счетов, категорий и операций;
- аналитика (разница доходов и расходов, группировка по категориям);
- пересчет баланса счета;
- импорт/экспорт данных в CSV/JSON/YAML;
- измерение времени выполнения пользовательских сценариев.

Демонстрация возможностей находится в `edu.hse.bankapp.app.Main`.

## SOLID и GRASP
- **SRP (Single Responsibility)**: отдельные классы для доменных сущностей, репозиториев, сервисов и фасадов.
- **OCP (Open/Closed)**: экспорт/импорт расширяем через новых посетителей/шаблоны.
- **DIP (Dependency Inversion)**: сервисы зависят от интерфейса `Repository`.
- **High Cohesion**: сервисы сгруппированы по бизнес‑задачам (операции, категории, аналитика).
- **Low Coupling**: фасады скрывают детали сервисов; команды не знают о реализациях репозиториев.

## Реализованные паттерны GoF
- **Фасад**: `BankAccountFacade`, `CategoryFacade`, `OperationFacade`, `AnalyticsFacade`.
- **Команда**: `Command` и конкретные команды в пакете `command`.
- **Декоратор**: `TimedCommandDecorator` измеряет время выполнения команд.
- **Шаблонный метод**: `ImportTemplate` и реализации `JsonImportTemplate`, `CsvImportTemplate`, `YamlImportTemplate`.
- **Посетитель**: `ExportVisitor` и реализации `JsonExportVisitor`, `CsvExportVisitor`, `YamlExportVisitor`.
- **Фабрика**: `DomainFactory` для централизованного создания доменных объектов.
- **Прокси**: `CachingRepositoryProxy` добавляет кэш поверх хранилища.

## DI‑контейнер
Используется простой контейнер `AppContainer` для регистрации и получения зависимостей.

## Как запустить
Требования: Java 17+, Gradle или Maven.

### Gradle
```bash
gradle run
```

### Maven
```bash
mvn package
java -cp target/bankapp-1.0-SNAPSHOT.jar edu.hse.bankapp.app.Main
```

После запуска в директории появятся файлы `export.json`, `export.csv`, `export.yaml`.
