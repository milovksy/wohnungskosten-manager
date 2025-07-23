package com.example.wohnungskosten_manager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApartmentRequestDto {
    @NotNull(message = "date should not be null")
    private LocalDate date;
    @NotBlank(message = "type should not be blank")
    private String type;
    @NotBlank(message = "description should not be blank")
    private String description;
    @Min(value = 0, message = "amount should not be negative")
    private int amount;
    private String category;
    private List<String> tags;
    @NotBlank(message = "userId should not be blank")
    private String userId;
}
