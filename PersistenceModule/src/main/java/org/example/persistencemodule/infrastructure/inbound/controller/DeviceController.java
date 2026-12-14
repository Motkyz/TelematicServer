package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.mappers.DeviceMapper;
import org.example.shared.domain.DeviceModel;
import org.example.shared.dto.CreateDeviceRequest;
import org.example.shared.dto.DeviceResponse;
import org.example.shared.port.in.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/devices")
@ExtensionMethod(DeviceMapper.class)
public class DeviceController {

    private final DeviceService service;

    @Autowired
    public DeviceController(DeviceService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<DeviceResponse> createDevice(
            @RequestBody CreateDeviceRequest device
    ) {
        DeviceResponse response = service.create(device).toResponse();
        return ResponseEntity.of(Optional.of(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeviceResponse> getDeviceById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-imei/{imeiName}")
    public ResponseEntity<DeviceResponse> getDeviceByImei(@PathVariable String imeiName) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping
    public ResponseEntity<List<DeviceResponse>> getAllDevices() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<DeviceResponse>> getDevicesByUser(@PathVariable UUID userId) {
//        List<DeviceResponse> responses = service.findByUserId(userId)
//                .stream()
//                .map(DeviceModel::toResponse)
//                .toList();
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeviceResponse> updateDevice(
            @PathVariable UUID id
//            @RequestBody UpdateDeviceRequest device
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsDevice(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
