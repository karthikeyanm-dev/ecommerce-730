package com.karthi.ecommerce730.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
