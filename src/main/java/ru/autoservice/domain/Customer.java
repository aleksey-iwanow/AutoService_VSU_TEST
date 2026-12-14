package ru.autoservice.domain;

public record Customer(long id, String name, String phone) {
    public Customer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Введите имя клиента");
        }
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Введите телефон клиента");
        }

        name = name.strip();
        phone = phone.strip();
    }
}
