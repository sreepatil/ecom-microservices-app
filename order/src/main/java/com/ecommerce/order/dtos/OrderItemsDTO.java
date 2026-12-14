package com.ecommerce.order.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderItemsDTO {

    private Long id;
    private String productId;
    private Integer quantity;
    private BigDecimal totalPrice;
    private BigDecimal subTotal;
}
