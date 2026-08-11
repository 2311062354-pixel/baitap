package com.example.registrationservice.controller;

import com.example.registrationservice.dto.RegistrationDTO;
import com.example.registrationservice.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(
            RegistrationService registrationService
    ) {
        this.registrationService = registrationService;
    }

    // POST /registrations
    @PostMapping
    public ResponseEntity<RegistrationDTO> create(
            @Valid @RequestBody RegistrationDTO dto
    ) {

        RegistrationDTO result =
                registrationService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }

    // GET /registrations
    @GetMapping
    public ResponseEntity<List<RegistrationDTO>> getAll() {

        return ResponseEntity.ok(
                registrationService.getAll()
        );
    }

    // GET /registrations/{id}
    @GetMapping("/{id}")
    public ResponseEntity<RegistrationDTO> getById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                registrationService.getById(id)
        );
    }

    // DELETE /registrations/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        registrationService.delete(id);

        return ResponseEntity.ok().build();
    }
}