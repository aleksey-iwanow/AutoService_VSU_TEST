package ru.autoservice.repository.inmemory;

import ru.autoservice.domain.OrderStatus;
import ru.autoservice.domain.RepairOrder;
import ru.autoservice.repository.RepairOrderRepository;

import java.util.List;
import java.util.Optional;

public final class InMemoryRepairOrderRepository implements RepairOrderRepository {
    private final InMemoryStore<RepairOrder> store = new InMemoryStore<>();

    @Override
    public RepairOrder add(long vehicleId, String description) {
        return store.add(id -> new RepairOrder(id, vehicleId, description, OrderStatus.NEW));
    }

    @Override
    public Optional<RepairOrder> findById(long id) {
        return store.findById(id);
    }

    @Override
    public List<RepairOrder> findByVehicleId(long vehicleId) {
        return store.findAll().stream().filter(order -> order.vehicleId() == vehicleId).toList();
    }

    @Override
    public void update(RepairOrder order) {
        store.update(order.id(), order);
    }
}
