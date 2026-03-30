package com.product.inventory.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.product.inventory.dto.CategoryRequestDTO;
import com.product.inventory.dto.CategoryResponseDTO;
import com.product.inventory.entity.Category;
import com.product.inventory.repository.CategoryRepository;
import com.product.inventory.service.CategoryService;

@Service
public class CategoryServiceIMPL implements CategoryService {
	private CategoryRepository categoryRepository;

	public CategoryServiceIMPL(CategoryRepository categoryRepository) {
		super();
		this.categoryRepository = categoryRepository;
	}

	@Override
	public CategoryResponseDTO addCategory(CategoryRequestDTO requestDTO) {
		Category category = new Category();
		category.setName(requestDTO.getName());

		Category savedCategory = categoryRepository.save(category);
		return mapToCategory(savedCategory);
	}

	@Override
	public List<CategoryResponseDTO> getCategories() {
		List<Category> all = categoryRepository.findAll();
		List<CategoryResponseDTO> list = all.stream().map(this::mapToCategory).collect(Collectors.toList());

		return list;
	}

	private CategoryResponseDTO mapToCategory(Category category) {
		CategoryResponseDTO responseDTO = new CategoryResponseDTO();
		responseDTO.setId(category.getId());
		responseDTO.setName(category.getName());

		return responseDTO;
	}
}
