package com.product.inventory.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product.inventory.dto.ProductRequestDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.dto.ProductUpdateDTO;
import com.product.inventory.response.ResponseMessage;
import com.product.inventory.service.ProductService;
import com.product.inventory.utility.Status;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	private ProductService productService;

	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	@PostMapping
	public ResponseEntity<ResponseMessage> addProduct(@Valid @RequestBody ProductRequestDTO requestDTO) {

		ProductResponseDTO responseDTO = productService.addProduct(requestDTO);

		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Product details inserted successfully", responseDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ResponseMessage> updateProduct(@PathVariable Long id,
			@RequestBody ProductUpdateDTO updateDTO) {

		ProductResponseDTO responseDTO = productService.updateProduct(id, updateDTO);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Product updated successfully", responseDTO);
		return ResponseEntity.ok(message);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseMessage> deleteProduct(@PathVariable Long id) {

		productService.deleteProduct(id);

		ResponseMessage message = new ResponseMessage(HttpStatus.NO_CONTENT.value(), Status.SUCCESS.name(),
				"Product deleted successfully");
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(message);
	}

	@GetMapping
	public ResponseEntity<ResponseMessage> getAllProducts(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortField,
			@RequestParam(defaultValue = "asc") String direction) {
		Page<ProductResponseDTO> products = productService.getAllProducts(page, size, sortField, direction);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"All products fetched successfully", products);
		return ResponseEntity.ok(message);
	}

}
