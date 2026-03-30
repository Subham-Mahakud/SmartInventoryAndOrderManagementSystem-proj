package com.product.inventory.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.inventory.dto.ProductRequestDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.service.ProductService;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ProductService productService;

	@Test
	void shouldAddProduct() throws JsonProcessingException, Exception {
		ProductRequestDTO requestDTO = new ProductRequestDTO("Iphone 17", 70000.0, 100, 1L);

		ProductResponseDTO responseDTO = new ProductResponseDTO();
		responseDTO.setId(1L);
		responseDTO.setName("Iphone 17");
		responseDTO.setPrice(70000.0);
		responseDTO.setCategoryId(1L);
		responseDTO.setCategoryName("Electronics");

		when(productService.addProduct(any(ProductRequestDTO.class))).thenReturn(responseDTO);

		mockMvc.perform(post("/api/v1//products").contentType(MediaType.APPLICATION_JSON)
				.content(new ObjectMapper().writeValueAsString(requestDTO)).accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.data.name").value("Iphone 17"))
				.andExpect(jsonPath("$.data.categoryName").value("Electronics"))
				.andExpect(jsonPath("$.data.price").value(70000.0));

	}
}
