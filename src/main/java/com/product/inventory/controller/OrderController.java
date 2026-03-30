package com.product.inventory.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.inventory.dto.OrderRequestDTO;
import com.product.inventory.dto.OrderResponseDTO;
import com.product.inventory.response.ResponseMessage;
import com.product.inventory.service.OrderService;
import com.product.inventory.utility.Status;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

	private OrderService orderService;

	public OrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}

	@PostMapping
	public ResponseEntity<ResponseMessage> placeOrder(@Valid @RequestBody OrderRequestDTO orderRequestDTO) {

		OrderResponseDTO orderResponseDTO = orderService.placeOrder(orderRequestDTO);

		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Order placed successfully", orderResponseDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseMessage> getOrder(
			@PathVariable @Positive(message = "Order id must be greater than 0") Long id) {

		OrderResponseDTO responseDTO = orderService.getOrderById(id);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Order found with id: " + id, responseDTO);
		return ResponseEntity.ok(message);
	}

}
