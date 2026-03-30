package com.product.inventory.service;

import org.springframework.data.domain.Page;

import com.product.inventory.dto.ProductRequestDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.dto.ProductUpdateDTO;

public interface ProductService {

	public ProductResponseDTO addProduct(ProductRequestDTO requestDTO);

	public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO updateDTO);

	public void deleteProduct(Long id);

	public Page<ProductResponseDTO> getAllProducts(int page, int size, String sortField, String direction);

}
