package ru.autoservice.repository.inmemory;

import ru.autoservice.domain.Customer;
import ru.autoservice.repository.CustomerRepository;

import java.util.List;
import java.util.Optional;

public final class InMemoryCustomerRepository implements CustomerRepository {
    private final InMemoryStore<Customer> store = new InMemoryStore<>();

    @Override
    public Customer add(String name, String phone) {
        return store.add(id -> new Customer(id, name, phone));
    }

    @Override
    public Optional<Customer> findById(long id) {
        return store.findById(id);
    }

    @Override
    public List<Customer> findAll() {
        return store.findAll();
    }
}
