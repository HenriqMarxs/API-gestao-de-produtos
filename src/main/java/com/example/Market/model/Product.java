package com.example.Market.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Data
public class Product {

    @Id
    private Long codebar;

    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validate;

    private Float price;

    private String lote;
}
