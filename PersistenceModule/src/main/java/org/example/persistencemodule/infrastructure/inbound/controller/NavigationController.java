package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.shared.domain.NavigationModel;
import org.example.shared.dto.NavigationResponse;
import org.example.shared.port.in.NavigationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/navigations")
//@ExtensionMethod(NavigationMapper.class)
public class NavigationController {

    private final NavigationService service;

    @Autowired
    public NavigationController(NavigationService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<NavigationResponse> createNavigation(
//            @RequestBody CreateNavigationRequest navigation
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}")
    public ResponseEntity<NavigationResponse> getNavigationById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-device/{deviceId}")
    public ResponseEntity<List<NavigationResponse>> getByDevice(@PathVariable UUID deviceId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/by-device/{deviceId}/between")
    public ResponseEntity<List<NavigationResponse>> getByDeviceAndTimeBetween(
            @PathVariable UUID deviceId,
            @RequestParam Instant from,
            @RequestParam Instant to
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<NavigationResponse> updateNavigation(
            @PathVariable UUID id
//            @RequestBody UpdateNavigationRequest navigation
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNavigation(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
