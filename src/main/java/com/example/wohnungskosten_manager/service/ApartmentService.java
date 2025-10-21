package com.example.wohnungskosten_manager.service;

import com.example.wohnungskosten_manager.dto.ApartmentRequestDto;
import com.example.wohnungskosten_manager.model.Apartment;
import com.example.wohnungskosten_manager.repository.ApartmentRepository;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentService.class);

    private final ApartmentRepository apartmentRepository;
    private final ObjectMapper objectMapper;

    public ApartmentService(ApartmentRepository apartmentRepository, ObjectMapper objectMapper) {
        this.apartmentRepository = apartmentRepository;
        this.objectMapper = objectMapper;
    }

    public Apartment createEntry(ApartmentRequestDto dto) {
        return apartmentRepository.save(convertEntry(dto));
    }

    public List<Apartment> getEntries() {
        return apartmentRepository.findAll();
    }

    public Apartment getEntryById(ObjectId id) {
        return apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found" + id));
    }

    public void deleteEntry(ObjectId id) {
        if (!apartmentRepository.existsById(id)) {
            LOGGER.warn("Apartment not found: {}", id);
        }
        apartmentRepository.deleteById(id);
    }

    public Apartment updateEntry(ObjectId id, ApartmentRequestDto dto) throws JsonMappingException {
        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found" + id));
        objectMapper.updateValue(apartment, dto);
        return apartmentRepository.save(apartment);
    }

    private Apartment convertEntry(ApartmentRequestDto dto) {
        return objectMapper.convertValue(dto, Apartment.class);
    }

}
