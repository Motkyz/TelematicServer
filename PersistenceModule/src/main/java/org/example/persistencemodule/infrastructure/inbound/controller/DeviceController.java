package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.mappers.DeviceMapper;
import org.example.shared.dto.CreateDeviceRequest;
import org.example.shared.dto.DeviceResponse;
import org.example.shared.port.in.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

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
}
