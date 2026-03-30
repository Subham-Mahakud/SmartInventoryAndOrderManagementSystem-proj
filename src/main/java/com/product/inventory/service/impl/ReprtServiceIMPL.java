package com.product.inventory.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.product.inventory.dto.DailyOrderReportDTO;
import com.product.inventory.dto.OrderReportDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.entity.Product;
import com.product.inventory.repository.OrderRepository;
import com.product.inventory.repository.ProductRepository;
import com.product.inventory.service.ReportService;

@Service
public class ReprtServiceIMPL implements ReportService {

	private final ProductRepository productRepository;
	private final OrderRepository orderRepository;

	public ReprtServiceIMPL(ProductRepository productRepository, OrderRepository orderRepository) {
		super();
		this.productRepository = productRepository;
		this.orderRepository = orderRepository;
	}

	@Override
	public List<ProductResponseDTO> getLowStockProducts(int threshold) {
		List<Product> lowStockProducts = productRepository.findLowStockProducts(threshold);
		return lowStockProducts.stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	@Override
	public OrderReportDTO getOrderReport(LocalDateTime startDate, LocalDateTime endDate) {

		Long totalOrders = orderRepository.countTotalOrders(startDate, endDate);
		BigDecimal totalRevenue = orderRepository.sumTotalOrders(startDate, endDate);

		if (startDate.isAfter(endDate)) {
			throw new IllegalArgumentException("Start date cannot be after end date");
		}

		if (totalOrders == null)
			totalOrders = 0L;
		if (totalRevenue == null)
			totalRevenue = BigDecimal.ZERO;

		return new OrderReportDTO(totalOrders, totalRevenue);
	}

	@Override
	public List<DailyOrderReportDTO> getDailyReport(LocalDateTime startDate, LocalDateTime endDate) {

		if (startDate.isAfter(endDate)) {
			throw new IllegalArgumentException("Start date cannot be after end date");
		}

		List<Object[]> results = orderRepository.getDailyReport(startDate, endDate);
		return results.stream().map(r -> new DailyOrderReportDTO(((java.sql.Date) r[0]).toLocalDate(),
				((Long) r[1]).longValue(), BigDecimal.valueOf(((Double) r[2])))).collect(Collectors.toList());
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

}
