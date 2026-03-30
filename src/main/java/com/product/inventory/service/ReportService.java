package com.product.inventory.service;

import java.time.LocalDateTime;
import java.util.List;

import com.product.inventory.dto.DailyOrderReportDTO;
import com.product.inventory.dto.OrderReportDTO;
import com.product.inventory.dto.ProductResponseDTO;

public interface ReportService {

	List<ProductResponseDTO> getLowStockProducts(int threshold);

	OrderReportDTO getOrderReport(LocalDateTime startDate, LocalDateTime endDate);

	List<DailyOrderReportDTO> getDailyReport(LocalDateTime startDate, LocalDateTime endDate);
}
