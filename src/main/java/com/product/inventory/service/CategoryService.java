package com.product.inventory.service;

import java.util.List;

import com.product.inventory.dto.CategoryRequestDTO;
import com.product.inventory.dto.CategoryResponseDTO;

public interface CategoryService {

	CategoryResponseDTO addCategory(CategoryRequestDTO requestDTO);

	List<CategoryResponseDTO> getCategories();

}
