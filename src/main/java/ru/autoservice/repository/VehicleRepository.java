package ru.autoservice.repository;

import ru.autoservice.domain.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {
    Vehicle add(long customerId, String brand, String model, String plate);

    Optional<Vehicle> findById(long id);

    boolean existsByPlate(String plate);

    List<Vehicle> findAll();
}
