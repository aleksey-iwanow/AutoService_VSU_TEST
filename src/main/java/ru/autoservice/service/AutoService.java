package ru.autoservice.service;

import ru.autoservice.domain.Customer;
import ru.autoservice.domain.RepairOrder;
import ru.autoservice.domain.Vehicle;
import ru.autoservice.repository.CustomerRepository;
import ru.autoservice.repository.RepairOrderRepository;
import ru.autoservice.repository.VehicleRepository;

import java.util.List;

public final class AutoService {
    private final CustomerRepository customers;
    private final VehicleRepository vehicles;
    private final RepairOrderRepository orders;

    public AutoService(CustomerRepository customers, VehicleRepository vehicles, RepairOrderRepository orders) {
        this.customers = customers;
        this.vehicles = vehicles;
        this.orders = orders;
    }

    public Customer registerCustomer(String name, String phone) {
        return customers.add(name, phone);
    }

    public Vehicle registerVehicle(long customerId, String brand, String model, String plate) {
        customers.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Клиент №" + customerId + " не найден"));

        String normalizedPlate = Vehicle.normalizePlate(plate);
        if (vehicles.existsByPlate(normalizedPlate)) {
            throw new IllegalArgumentException("Автомобиль с таким госномером уже зарегистрирован");
        }
        return vehicles.add(customerId, brand, model, normalizedPlate);
    }

    public RepairOrder openOrder(long vehicleId, String description) {
        findVehicle(vehicleId);
        return orders.add(vehicleId, description);
    }

    public void startRepair(long orderId) {
        orders.update(findOrder(orderId).start());
    }

    public void completeRepair(long orderId) {
        orders.update(findOrder(orderId).complete());
    }

    public List<Customer> listCustomers() {
        return customers.findAll();
    }

    public List<Vehicle> listVehicles() {
        return vehicles.findAll();
    }

    public List<RepairOrder> repairHistory(long vehicleId) {
        findVehicle(vehicleId);
        return orders.findByVehicleId(vehicleId);
    }

    private Vehicle findVehicle(long id) {
        return vehicles.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Автомобиль №" + id + " не найден"));
    }

    private RepairOrder findOrder(long id) {
        return orders.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Заказ №" + id + " не найден"));
    }
}
