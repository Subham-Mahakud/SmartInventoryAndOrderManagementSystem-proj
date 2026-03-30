package com.product.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {
	@NotBlank(message = "Name can't be empty")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	private String name;
	
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be more than zero")
	private Double price;
	
	@PositiveOrZero(message = "Stock can't be negative")
	private int stock;
	
	@NotNull(message = "Category id required")
	@Positive(message = "Category id must be valid")
	private Long categoryId;
}
