package com.product.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdateDTO {

	@NotBlank(message = "Name can't be empty")
	private String name;

	@NotNull(message = "Price is required")
	@Positive(message = "Price must be more than zero")
	private Double price;

	@PositiveOrZero(message = "Stock can't be negative")
	private Integer stock;

	@Positive(message = "Category id must be valid")
	private Long categoryId;
}
