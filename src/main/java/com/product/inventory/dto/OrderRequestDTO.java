package com.product.inventory.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {
	@NotNull(message = "Order items can't be empty")
	@NotEmpty(message = "Order items can't be empty")
	private List<OrderItemRequestDTO> items;
}
