package com.example.wohnungskosten_manager.service;

import com.example.wohnungskosten_manager.dto.ApartmentRequestDto;
import com.example.wohnungskosten_manager.model.Apartment;
import com.example.wohnungskosten_manager.mapper.ApartmentMapper;
import com.example.wohnungskosten_manager.repository.ApartmentRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentService.class);

    private final ApartmentRepository apartmentRepository;

    public ApartmentService(ApartmentRepository apartmentRepository) {
        this.apartmentRepository = apartmentRepository;
    }

    public List<Apartment> allApartments() {
        return apartmentRepository.findAll();
    }

    public Apartment entryById(ObjectId id) {
        return apartmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Apartment not found" + id));
    }

    public Apartment saveEntry(Apartment apartment) {
        return apartmentRepository.save(apartment);
    }

    public void deleteEntry(ObjectId id) {
        if (!apartmentRepository.existsById(id)) {
            LOGGER.warn("Apartment not found: {}", id);
        }
        apartmentRepository.deleteById(id);
    }

    public Apartment updateEntry(ObjectId id, ApartmentRequestDto dto) {
        Apartment apartment = apartmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Apartment not found" + id));
        ApartmentMapper.toExistingEntity(dto, apartment);
        return apartmentRepository.save(apartment);
    }

}
