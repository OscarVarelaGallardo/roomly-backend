package com.roomly.app.properties.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PropertyResponse {
    private Long id;
    private String title;
    private String city;
    private Double price;
}