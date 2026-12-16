package com.commerce.product_service.dto;

import java.math.BigDecimal;

public record ProductResponse(Long productId, String productName, BigDecimal price, Integer qty) {

}
