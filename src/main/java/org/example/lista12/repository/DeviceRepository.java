package org.example.lista12.repository;

import org.example.lista12.model.Device;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

public class DeviceRepository {

    private final Map<Long, Device> database = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Device save(Device device) {
        if (device.getId() == null) {
            device.setId(idGenerator.getAndIncrement());
        }
        database.put(device.getId(), device);
        return device;
    }

    public List<Device> findAll() {
        return new ArrayList<>(database.values());
    }

    public Optional<Device> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    public void deleteById(Long id) {
        database.remove(id);
    }
}