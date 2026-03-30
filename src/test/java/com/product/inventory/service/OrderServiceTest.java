package com.product.inventory.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.product.inventory.dto.OrderItemRequestDTO;
import com.product.inventory.dto.OrderRequestDTO;
import com.product.inventory.dto.OrderResponseDTO;
import com.product.inventory.entity.Category;
import com.product.inventory.entity.Order;
import com.product.inventory.entity.OrderItem;
import com.product.inventory.entity.Product;
import com.product.inventory.repository.OrderRepository;
import com.product.inventory.repository.ProductRepository;
import com.product.inventory.service.impl.OrderServiceIMPL;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

	@Mock
	private OrderRepository orderRepository;

	@Mock
	private ProductRepository productRepository;

	@InjectMocks
	private OrderServiceIMPL orderService;

	@Test
	void shouldPlaceOrder() {

		OrderItemRequestDTO itemRequestDTO = new OrderItemRequestDTO(1L, 2);
		OrderRequestDTO requestDTO = new OrderRequestDTO(List.of(itemRequestDTO));

		Order order = new Order();
		order.setId(1L);
		order.setTotalPrice(140000.0);

		OrderItem orderItem = new OrderItem();
		orderItem.setId(1L);
		orderItem.setOrder(order);

		Product product = new Product(1L, "Iphone 17", 70000.0, 100, null);
		product.setCategory(new Category(1L, "Electronics", List.of(product)));
		orderItem.setProduct(product);
		orderItem.setQuantity(2);
		orderItem.setPrice(140000.0);

		order.setOrderItems(List.of(orderItem));

		when(productRepository.findAllByIdForUpdate(List.of(1L))).thenReturn(List.of(product));
		when(orderRepository.save(any(Order.class))).thenReturn(order);

		OrderResponseDTO placedOrder = orderService.placeOrder(requestDTO);

		Assertions.assertNotNull(placedOrder);
		Assertions.assertEquals(placedOrder.getOrderId(), 1L);
		Assertions.assertEquals(placedOrder.getTotalPrice(), 140000.0);
		Assertions.assertEquals(placedOrder.getItems().get(0).getProductName(), "Iphone 17");
		Assertions.assertEquals(placedOrder.getItems().get(0).getQuantity(), 2);
		Assertions.assertEquals(placedOrder.getItems().get(0).getPrice(), 70000.0);

		verify(productRepository).findAllByIdForUpdate(List.of(1L));
		verify(orderRepository).save(any(Order.class));
	}
}
