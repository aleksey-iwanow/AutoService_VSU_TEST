package ru.autoservice.repository;

import ru.autoservice.domain.RepairOrder;

import java.util.List;
import java.util.Optional;

public interface RepairOrderRepository {
    RepairOrder add(long vehicleId, String description);

    Optional<RepairOrder> findById(long id);

    List<RepairOrder> findByVehicleId(long vehicleId);

    void update(RepairOrder order);
}
