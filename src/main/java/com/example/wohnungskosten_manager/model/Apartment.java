package com.example.wohnungskosten_manager.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Document("cost_manager")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Apartment implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    private ObjectId id;
    @JsonFormat(shape =  JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String type;
    private String description;
    private String amount;
    private String category;
    private List<String> tags;
    private String userId;
}
