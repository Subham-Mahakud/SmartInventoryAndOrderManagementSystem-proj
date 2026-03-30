package com.product.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequestDTO {

	@NotNull(message = "Product id can't be empty")
	@Positive(message = "Product must be greater than zero")
	private Long productId; // which product to buy

	@Positive(message = "Quantity must be greater than zero")
	private int quantity; // how many units
}
