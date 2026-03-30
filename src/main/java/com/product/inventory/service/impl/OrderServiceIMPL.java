package com.product.inventory.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.product.inventory.dto.OrderItemRequestDTO;
import com.product.inventory.dto.OrderItemResponseDTO;
import com.product.inventory.dto.OrderRequestDTO;
import com.product.inventory.dto.OrderResponseDTO;
import com.product.inventory.entity.Order;
import com.product.inventory.entity.OrderItem;
import com.product.inventory.entity.Product;
import com.product.inventory.exception.OutOfStockException;
import com.product.inventory.exception.ResourceNotFoundException;
import com.product.inventory.repository.OrderRepository;
import com.product.inventory.repository.ProductRepository;
import com.product.inventory.service.OrderService;

@Service
public class OrderServiceIMPL implements OrderService {

	private final static Logger log = LoggerFactory.getLogger(OrderServiceIMPL.class);
	private OrderRepository orderRepository;
	private ProductRepository productRepository;

	public OrderServiceIMPL(OrderRepository orderRepository, ProductRepository productRepository) {
		super();
		this.orderRepository = orderRepository;
		this.productRepository = productRepository;
	}

	@Override
	@Transactional
	public OrderResponseDTO placeOrder(OrderRequestDTO orderRequestDTO) {

		log.info("=== ORDER PROCESS START ===");
		long startTime = System.currentTimeMillis();
		log.info("Placing order with items: {}", orderRequestDTO.getItems().size());

		// mapping total quantity of requested product id
		final Map<Long, Integer> productQuantityMap = orderRequestDTO.getItems().stream().collect(
				Collectors.toMap(OrderItemRequestDTO::getProductId, OrderItemRequestDTO::getQuantity, Integer::sum));

		log.debug("Merged product quantities: {}", productQuantityMap);

		// getting requested products from DB
		List<Long> productIds = new ArrayList<>(productQuantityMap.keySet());
		log.debug("Fetching products with IDs: {}", productIds);
		List<Product> products = productRepository.findAllByIdForUpdate(productIds);

		// checking whether all requested products are available in DB
		if (products.size() != productIds.size()) {
			log.warn("Some products not found. Requested IDs: {}", productIds);
			throw new ResourceNotFoundException("Some products not found");
		}

		// mapping id with product
		final Map<Long, Product> allProduct = products.stream().collect(Collectors.toMap(Product::getId, p -> p));

		// creating order object
		Order order = new Order();
		List<OrderItem> itemList = new ArrayList<>();

		// total price calculation stock update
		Double totalPrice = 0.0;
		for (Entry<Long, Integer> entry : productQuantityMap.entrySet()) {

			Product product = allProduct.get(entry.getKey());
			if (entry.getValue() > product.getStock()) {
				log.warn("Product out of stock: {} (available: {}, requested: {})", product.getName(),
						product.getStock(), entry.getValue());
				throw new OutOfStockException(
						"Product " + product.getName() + " available stock: " + product.getStock());
			}
			double price = entry.getValue() * product.getPrice();
			totalPrice += price;
			product.setStock(product.getStock() - entry.getValue());
			// allProduct.put(entry.getKey(), product); because in above line we are
			// updating product

			// order item object value initialization and add into list
			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(order);
			orderItem.setProduct(product);
			orderItem.setQuantity(entry.getValue());
			orderItem.setPrice(price);
			itemList.add(orderItem);

			log.debug("OrderItem -> product={}, quantity={}, totalPrice={}", product.getName(), entry.getValue(),
					price);
		}

		// all updated product save in DB
		// productRepository.saveAll(allProduct.values()); here we are modifying the
		// reference in a Transaction so JPA automatically updates it

		order.setTotalPrice(totalPrice);
		order.setOrderItems(itemList);

		// order save into DB
		log.info("Final order summary: items={}, totalPrice={}", itemList.size(), totalPrice);
		Order savedOrder = orderRepository.save(order);

		log.info("Order placed successfully: Order ID = {}, Total Price = {}", savedOrder.getId(), totalPrice);
		log.info("Order processing completed in {} ms", System.currentTimeMillis() - startTime);
		log.info("=== ORDER PROCESS END ===");
		return mapToDTO(savedOrder);
	}

	@Override
	public OrderResponseDTO getOrderById(Long id) {

		log.info("Fetching order with ID {}", id);

		Order order = orderRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("No product available with id " + id));
		return mapToDTO(order);

	}

	private OrderResponseDTO mapToDTO(Order order) {

		List<OrderItemResponseDTO> responseDTOList = new ArrayList<>();

		for (OrderItem item : order.getOrderItems()) {

			OrderItemResponseDTO itemResponseDTO = new OrderItemResponseDTO();
			itemResponseDTO.setProductId(item.getProduct().getId());
			itemResponseDTO.setProductName(item.getProduct().getName());
			itemResponseDTO.setPrice(item.getPrice() / item.getQuantity());// unit price at time of order
			itemResponseDTO.setQuantity(item.getQuantity());
			itemResponseDTO.setTotalPrice(item.getPrice());

			responseDTOList.add(itemResponseDTO);
		}

		OrderResponseDTO responseDTO = new OrderResponseDTO();
		responseDTO.setItems(responseDTOList);
		responseDTO.setOrderId(order.getId());
		responseDTO.setOrderDate(order.getOrderDate());
		responseDTO.setTotalPrice(order.getTotalPrice());

		return responseDTO;
	}

}
