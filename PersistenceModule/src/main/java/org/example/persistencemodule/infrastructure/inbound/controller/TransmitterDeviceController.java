package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.shared.domain.TransmitterDeviceModel;
import org.example.shared.dto.TransmitterDeviceResponse;
import org.example.shared.port.in.TransmitterDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/transmitter-devices")
//@ExtensionMethod(TransmitterDeviceMapper.class)
public class TransmitterDeviceController {

    private final TransmitterDeviceService service;

    @Autowired
    public TransmitterDeviceController(TransmitterDeviceService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<TransmitterDeviceResponse> createTransmitterDevice(
//            @RequestBody CreateTransmitterDeviceRequest transmitterDevice
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransmitterDeviceResponse> getById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-transmitter/{transmitterId}")
    public ResponseEntity<List<TransmitterDeviceResponse>> getByTransmitter(
            @PathVariable UUID transmitterId
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-device/{deviceId}")
    public ResponseEntity<List<TransmitterDeviceResponse>> getByDevice(
            @PathVariable UUID deviceId
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-transmitter-and-device")
    public ResponseEntity<TransmitterDeviceResponse> getByTransmitterAndDevice(
            @RequestParam UUID transmitterId,
            @RequestParam UUID deviceId
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransmitterDeviceResponse> update(
            @PathVariable UUID id
//            @RequestBody UpdateTransmitterDeviceRequest transmitterDevice
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/by-transmitter-and-device")
    public ResponseEntity<Void> deleteByTransmitterAndDevice(
            @RequestParam UUID transmitterId,
            @RequestParam UUID deviceId
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/exists")
    public ResponseEntity<Boolean> existsByTransmitterAndDevice(
            @RequestParam UUID transmitterId,
            @RequestParam UUID deviceId
    ) {
        return ResponseEntity.ok(service.existsByTransmitterIdAndDeviceId(transmitterId, deviceId));
    }
}
