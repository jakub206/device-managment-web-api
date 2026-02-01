package org.example.lista12.service;

import org.example.lista12.model.Device;
import org.example.lista12.model.Laptop;
import org.example.lista12.repository.DeviceRepository;

import java.util.List;

public class DeviceService {
    private DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    // Assigning to dev
    public Device assignDeviceTo(Long deviceId, String employee) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found"));

        if (!device.canBeAssignToDev()) {
            throw new RuntimeException("This device can not be assigned to a developer!");
        }

        device.assignTo(employee);
        return deviceRepository.save(device);
    }

    // Making device free
    public Device makeFree(Long deviceId) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found"));
        device.makeFree();
        return deviceRepository.save(device);
    }

    // READ
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    public Device getDevice(Long id) {
        return deviceRepository.findById(id).orElseThrow(() -> new RuntimeException("Device not found"));
    }

    // CREATE
    public Device addDevice(Device device) {
        return deviceRepository.save(device);
    }

    // UPDATE
    public Device updateDevice(Long id, Device newData) {

        if (deviceRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Device not found with id: " + id);
        }

        newData.setId(id);
        return deviceRepository.save(newData);
    }

    // DELETE
    public void removeDevice(Long id) {
        deviceRepository.deleteById(id);
    }
}
