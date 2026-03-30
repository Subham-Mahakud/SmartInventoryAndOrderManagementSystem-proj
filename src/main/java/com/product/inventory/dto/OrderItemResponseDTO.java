package com.product.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemResponseDTO {
	private Long productId; // product ID
	private String productName; // product name
	private double price; // unit price at time of order
	private int quantity; // quantity ordered
	private double totalPrice; // price * quantity
}
