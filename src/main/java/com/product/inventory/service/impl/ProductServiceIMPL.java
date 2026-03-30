package com.product.inventory.service.impl;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.product.inventory.dto.ProductRequestDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.dto.ProductUpdateDTO;
import com.product.inventory.entity.Category;
import com.product.inventory.entity.Product;
import com.product.inventory.exception.ResourceNotFoundException;
import com.product.inventory.repository.CategoryRepository;
import com.product.inventory.repository.ProductRepository;
import com.product.inventory.service.ProductService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceIMPL implements ProductService {
	private ProductRepository productRepository;
	private CategoryRepository categoryRepository;

	public ProductServiceIMPL(ProductRepository productRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	@Override
	@CacheEvict(value = "products", allEntries = true)
	public ProductResponseDTO addProduct(ProductRequestDTO requestDTO) {
		Product product = new Product();
		product.setName(requestDTO.getName());
		product.setPrice(requestDTO.getPrice());
		product.setStock(requestDTO.getStock());

		Category category = categoryRepository.findById(requestDTO.getCategoryId()).orElseThrow(
				() -> new ResourceNotFoundException("No category available with id " + requestDTO.getCategoryId()));
		product.setCategory(category);

		Product save = productRepository.save(product);
		ProductResponseDTO responseDTO = this.mapToDTO(save);

		return responseDTO;
	}

	@Override
	@CacheEvict(value = "products", allEntries = true)
	public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO updateDTO) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No product available with id " + id));
		if (updateDTO.getName() != null && !updateDTO.getName().isBlank()) {
			product.setName(updateDTO.getName());
		}
		if (updateDTO.getPrice() > 0) {
			product.setPrice(updateDTO.getPrice());
		}
		if (updateDTO.getStock() >= 0) {
			product.setStock(updateDTO.getStock());
		}
		if (updateDTO.getCategoryId() > 0) {
			Category category = categoryRepository.findById(updateDTO.getCategoryId()).orElseThrow(
					() -> new ResourceNotFoundException("No category available with id " + updateDTO.getCategoryId()));
			product.setCategory(category);
		}
		Product save = productRepository.save(product);

		ProductResponseDTO responseDTO = this.mapToDTO(save);

		return responseDTO;
	}

	@Override
	@CacheEvict(value = "products", allEntries = true)
	public void deleteProduct(Long id) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No product available with id " + id));
		productRepository.delete(product);
	}

	@Override
	@Cacheable(value = "products", key = "{#page, #size, #sortField, #direction}")
	public Page<ProductResponseDTO> getAllProducts(int page, int size, String sortField, String direction) {

		long start = System.currentTimeMillis();
		this.simulateSlowService();

		Sort sort = direction.equalsIgnoreCase("asc") || direction.equalsIgnoreCase("ascending")
				? Sort.by(sortField).ascending()
				: Sort.by(sortField).descending();
		PageRequest pageRequest = PageRequest.of(page, size, sort);

		log.info("Fetching products from DB...");
		Page<Product> productPage = productRepository.findAll(pageRequest);

		Page<ProductResponseDTO> dtoPage = productPage.map(this::mapToDTO); // for converting Page<Product> to
																			// Page<ProductResponseDTO>
		long end = System.currentTimeMillis();
		log.info("Time taken: {} ms", (end - start));
		return dtoPage;

	}

	private ProductResponseDTO mapToDTO(Product product) {
		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setPrice(product.getPrice());
		dto.setStock(product.getStock());
		dto.setCategoryId(product.getCategory().getId());
		dto.setCategoryName(product.getCategory().getName());
		return dto;
	}

	private void simulateSlowService() {
		try {
			Thread.sleep(3000); // 3 seconds delay
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
