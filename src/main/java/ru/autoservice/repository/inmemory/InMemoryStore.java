package ru.autoservice.repository.inmemory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.LongFunction;

final class InMemoryStore<T> {
    private final Map<Long, T> entries = new LinkedHashMap<>();
    private long nextId = 1;

    T add(LongFunction<T> createEntry) {
        T entry = createEntry.apply(nextId);
        entries.put(nextId, entry);
        nextId++;
        return entry;
    }

    Optional<T> findById(long id) {
        return Optional.ofNullable(entries.get(id));
    }

    List<T> findAll() {
        return List.copyOf(entries.values());
    }

    void update(long id, T entry) {
        if (entries.replace(id, entry) == null) {
            throw new IllegalArgumentException("Запись не найдена: " + id);
        }
    }
}
