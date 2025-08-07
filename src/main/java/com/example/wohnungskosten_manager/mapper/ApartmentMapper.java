package com.example.wohnungskosten_manager.mapper;

import com.example.wohnungskosten_manager.dto.ApartmentRequestDto;
import com.example.wohnungskosten_manager.model.Apartment;

public class ApartmentMapper {

    private ApartmentMapper() {}

    public static Apartment toEntity(ApartmentRequestDto dto) {
        return Apartment.builder()
                .date(dto.getDate())
                .type(dto.getType())
                .description(dto.getDescription())
                .amount(dto.getAmount())
                .category(dto.getCategory())
                .tags(dto.getTags())
                .userId(dto.getUserId())
                .build();
    }

    public static void toExistingEntity(ApartmentRequestDto dto, Apartment apartment) {
        apartment.setDate(dto.getDate());
        apartment.setType(dto.getType());
        apartment.setDescription(dto.getDescription());
        apartment.setAmount(dto.getAmount());
        apartment.setCategory(dto.getCategory());
        apartment.setTags(dto.getTags());
        apartment.setUserId(dto.getUserId());
    }

}
