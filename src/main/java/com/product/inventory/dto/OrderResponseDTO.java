package com.product.inventory.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {
	private Long orderId;
	private LocalDateTime orderDate; // timestamp when order was placed
	private double totalPrice; // sum of all items
	private List<OrderItemResponseDTO> items;
}
