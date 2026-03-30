package com.product.inventory.service;

import com.product.inventory.dto.OrderRequestDTO;
import com.product.inventory.dto.OrderResponseDTO;

public interface OrderService {

	OrderResponseDTO placeOrder(OrderRequestDTO orderRequestDTO);

	OrderResponseDTO getOrderById(Long id);

}
