package com.product.inventory.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.product.inventory.dto.OrderItemRequestDTO;
import com.product.inventory.dto.OrderItemResponseDTO;
import com.product.inventory.dto.OrderRequestDTO;
import com.product.inventory.dto.OrderResponseDTO;
import com.product.inventory.service.OrderService;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private OrderService orderService;

	@Test
	void shouldPlaceOrder() throws JsonProcessingException, Exception {

		OrderItemRequestDTO itemRequestDTO = new OrderItemRequestDTO(1L, 2);
		OrderRequestDTO requestDTO = new OrderRequestDTO(List.of(itemRequestDTO));

		OrderResponseDTO responseDTO = new OrderResponseDTO();
		responseDTO.setOrderId(1L);
		responseDTO.setTotalPrice(140000.0);

		OrderItemResponseDTO itemResponseDTO = new OrderItemResponseDTO();
		itemResponseDTO.setProductId(1L);
		itemResponseDTO.setProductName("Iphone 17");
		itemResponseDTO.setQuantity(2);
		itemResponseDTO.setPrice(70000.0);
		itemResponseDTO.setTotalPrice(140000.0);
		responseDTO.setItems(List.of(itemResponseDTO));

		when(orderService.placeOrder(any(OrderRequestDTO.class))).thenReturn(responseDTO);

		mockMvc.perform(post("/api/v1/orders").contentType(MediaType.APPLICATION_JSON)
				.content(new ObjectMapper().writeValueAsString(requestDTO)).accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.data.orderId").value(1L))
				.andExpect(jsonPath("$.data.totalPrice").value(140000.0))
				.andExpect(jsonPath("$.data.items[0].productName").value("Iphone 17"))
				.andExpect(jsonPath("$.data.items[0].quantity").value(2))
				.andExpect(jsonPath("$.data.items[0].price").value(70000.0));
	}
}
