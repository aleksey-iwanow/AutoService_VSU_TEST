package ru.autoservice.repository.inmemory;

import ru.autoservice.domain.Vehicle;
import ru.autoservice.repository.VehicleRepository;

import java.util.List;
import java.util.Optional;

public final class InMemoryVehicleRepository implements VehicleRepository {
    private final InMemoryStore<Vehicle> store = new InMemoryStore<>();

    @Override
    public Vehicle add(long customerId, String brand, String model, String plate) {
        return store.add(id -> new Vehicle(id, customerId, brand, model, plate));
    }

    @Override
    public Optional<Vehicle> findById(long id) {
        return store.findById(id);
    }

    @Override
    public boolean existsByPlate(String plate) {
        return store.findAll().stream().anyMatch(vehicle -> vehicle.plate().equals(plate));
    }

    @Override
    public List<Vehicle> findAll() {
        return store.findAll();
    }
}
