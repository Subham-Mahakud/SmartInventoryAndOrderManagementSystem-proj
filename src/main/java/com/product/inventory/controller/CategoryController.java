package com.product.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.inventory.dto.CategoryRequestDTO;
import com.product.inventory.dto.CategoryResponseDTO;
import com.product.inventory.response.ResponseMessage;
import com.product.inventory.service.CategoryService;
import com.product.inventory.utility.Status;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

	private CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		super();
		this.categoryService = categoryService;
	}

	@PostMapping
	public ResponseEntity<ResponseMessage> addCategory(@Valid @RequestBody CategoryRequestDTO requestDTO) {

		CategoryResponseDTO responseDTO = categoryService.addCategory(requestDTO);

		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Category details inserted successfully", responseDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	@GetMapping
	public ResponseEntity<ResponseMessage> getCategories() {

		List<CategoryResponseDTO> categories = categoryService.getCategories();

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Category details fetched successfully", categories);
		return ResponseEntity.ok(message);
	}

}
