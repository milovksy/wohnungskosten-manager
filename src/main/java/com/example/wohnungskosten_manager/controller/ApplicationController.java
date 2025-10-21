package com.example.wohnungskosten_manager.controller;

import com.example.wohnungskosten_manager.model.Apartment;
import com.example.wohnungskosten_manager.dto.ApartmentRequestDto;
import com.example.wohnungskosten_manager.service.ApartmentService;
import com.fasterxml.jackson.databind.JsonMappingException;
import jakarta.validation.Valid;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/apartment/management")
public class ApplicationController {

    private final ApartmentService apartmentService;
    static final Logger LOGGER = LoggerFactory.getLogger(ApplicationController.class);

    public ApplicationController(ApartmentService apartmentService) {
        this.apartmentService = apartmentService;
    }

    @GetMapping
    public ResponseEntity<List<Apartment>> findAll() {
        return new ResponseEntity<>(apartmentService.getEntries(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apartment> getById(@PathVariable ObjectId id) {
        return ResponseEntity.ok(apartmentService.getEntryById(id));
    }

    @PostMapping
    public ResponseEntity<Apartment> createEntry(@Valid @RequestBody ApartmentRequestDto dto) {
        Apartment apartment = apartmentService.createEntry(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(apartment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable String id) {
        apartmentService.deleteEntry(new ObjectId(id));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Apartment> updateEntry(@PathVariable String id, @Valid @RequestBody ApartmentRequestDto dto) {
        try {
            Apartment apartment = apartmentService.updateEntry(new ObjectId(id), dto);
            return ResponseEntity.ok(apartment);
        } catch (JsonMappingException e) {
            LOGGER.warn("Failed to map DTO to Apartment entity for update: {}", e.getMessage(), e);
            return ResponseEntity.badRequest().build();
        }
    }
}
