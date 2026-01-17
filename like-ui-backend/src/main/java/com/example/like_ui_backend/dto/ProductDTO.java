package com.example.like_ui_backend.dto;

import java.math.BigDecimal;

public record ProductDTO(
        String productCode,
        String name,
        BigDecimal price,
        Integer stock,
        String imageUrl
) {
}
