package ru.autoservice.domain;

import java.util.Locale;

public record Vehicle(long id, long customerId, String brand, String model, String plate) {
    public Vehicle {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Введите марку автомобиля");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Введите модель автомобиля");
        }

        brand = brand.strip();
        model = model.strip();
        plate = normalizePlate(plate);
    }

    public static String normalizePlate(String plate) {
        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException("Введите госномер автомобиля");
        }
        return plate.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
    }
}
