package org.example.persistencemodule.infrastructure.inbound.controller;

import lombok.experimental.ExtensionMethod;
import org.example.shared.domain.CompanyModel;
import org.example.shared.dto.CompanyResponse;
import org.example.shared.port.in.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/companies")
//@ExtensionMethod(CompanyMapper.class)
public class CompanyController {

    private final CompanyService service;

    @Autowired
    public CompanyController(CompanyService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> createCompany(
//            @RequestBody CreateCompanyRequest company
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAllCompanies() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable UUID id
//            @RequestBody UpdateCompanyRequest company
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> existsCompany(@PathVariable UUID id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
