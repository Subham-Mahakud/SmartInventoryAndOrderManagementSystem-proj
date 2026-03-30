package com.product.inventory.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.product.inventory.dto.ProductRequestDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.entity.Category;
import com.product.inventory.entity.Product;
import com.product.inventory.repository.CategoryRepository;
import com.product.inventory.repository.ProductRepository;
import com.product.inventory.service.impl.ProductServiceIMPL;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

	@Mock
	private ProductRepository productRepository;
	
	 @Mock
	 private CategoryRepository categoryRepository;

	@InjectMocks
	private ProductServiceIMPL productService;

	@Test
	void shouldAddProduct() {
		ProductRequestDTO requestDTO = new ProductRequestDTO("Iphone 17", 70000.0, 100, 1L);

		Product product = new Product();
		product.setId(1L);
		product.setName("Iphone 17");
		product.setPrice(70000.0);
		product.setStock(100);

		Category category = new Category();
		category.setName("Electronics");
		category.setProducts(List.of(product));
		product.setCategory(category);
		
		when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
		when(productRepository.save(any(Product.class))).thenReturn(product);
		
		ProductResponseDTO response = productService.addProduct(requestDTO);
		
		Assertions.assertNotNull(response);
		Assertions.assertEquals(response.getId(), 1L);
		Assertions.assertEquals(response.getName(), "Iphone 17");
		Assertions.assertEquals(response.getCategoryName(), "Electronics");
		
		verify(productRepository).save(any(Product.class));

	}
}
