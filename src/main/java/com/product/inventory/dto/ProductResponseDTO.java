package com.product.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {
	private Long id;
	private String name;
	private double price;
	private int stock;
	private Long categoryId;
	private String categoryName;
}