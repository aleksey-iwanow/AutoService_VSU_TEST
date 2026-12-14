package ru.autoservice.domain;

import java.util.Objects;

public record RepairOrder(long id, long vehicleId, String description, OrderStatus status) {
    public RepairOrder {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Введите описание ремонта");
        }
        description = description.strip();
        Objects.requireNonNull(status, "Статус заказа обязателен");
    }

    public RepairOrder start() {
        if (status != OrderStatus.NEW) {
            throw new IllegalStateException("Начать ремонт можно только для нового заказа");
        }
        return new RepairOrder(id, vehicleId, description, OrderStatus.IN_PROGRESS);
    }

    public RepairOrder complete() {
        if (status != OrderStatus.IN_PROGRESS) {
            throw new IllegalStateException("Завершить можно только заказ, который находится в работе");
        }
        return new RepairOrder(id, vehicleId, description, OrderStatus.COMPLETED);
    }
}
