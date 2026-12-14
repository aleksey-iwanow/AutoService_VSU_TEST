package ru.autoservice.repository;

import ru.autoservice.domain.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    Customer add(String name, String phone);

    Optional<Customer> findById(long id);

    List<Customer> findAll();
}
