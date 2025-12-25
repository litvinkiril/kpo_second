package edu.hse.bankapp.di;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AppContainer {
    private final Map<Class<?>, Supplier<?>> providers = new HashMap<>();

    public <T> void register(Class<T> type, Supplier<T> supplier) {
        providers.put(type, supplier);
    }

    public <T> T resolve(Class<T> type) {
        Supplier<?> supplier = providers.get(type);
        if (supplier == null) {
            throw new IllegalStateException("No provider registered for " + type.getName());
        }
        return type.cast(supplier.get());
    }
}
