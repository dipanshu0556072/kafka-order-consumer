package com.example.order.dto;

import java.math.BigDecimal;

public record ProductDTO(
        Long id,
        String productCode,
        String name,
        BigDecimal price,
        Integer stock,
        String imageUrl
) {
}
