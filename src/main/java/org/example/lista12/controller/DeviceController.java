package org.example.lista12.controller;

import org.example.lista12.model.Device;
import org.example.lista12.repository.DeviceRepository;
import org.example.lista12.service.DeviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {
    private final DeviceService deviceService;

    public DeviceController() {
        this.deviceService = new DeviceService(new DeviceRepository());
    }

    @GetMapping
    public List<Device> getDevices() {
        return deviceService.getAllDevices();
    }

    @PostMapping
    public Device createDevice(@RequestBody Device device) {
        return deviceService.addDevice(device);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDevice(@PathVariable Long id) {
        return ResponseEntity.ok(deviceService.getDevice(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDevice(@PathVariable Long id, @RequestBody Device updatedDevice) {
        return ResponseEntity.ok(deviceService.updateDevice(id, updatedDevice));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        deviceService.removeDevice(id);
    }

    @PostMapping("/{id}/assign")
    public Device assignTo(@PathVariable Long id, @RequestParam String employee) {
        return deviceService.assignDeviceTo(id, employee);
    }

    @PostMapping("/{id}/makeFree")
    public Device makeFree(@PathVariable Long id) {
        return deviceService.makeFree(id);
    }
}
