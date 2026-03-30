package com.product.inventory.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product.inventory.dto.DailyOrderReportDTO;
import com.product.inventory.dto.OrderReportDTO;
import com.product.inventory.dto.ProductResponseDTO;
import com.product.inventory.response.ResponseMessage;
import com.product.inventory.service.ReportService;
import com.product.inventory.utility.Status;

import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

	private final ReportService reportService;

	public ReportController(ReportService reportService) {
		super();
		this.reportService = reportService;
	}

	@GetMapping("/low-stock")
	public ResponseEntity<ResponseMessage> getLowStockProducts(
			@RequestParam(defaultValue = "5") @PositiveOrZero int threshold) {

		List<ProductResponseDTO> lowStockProducts = reportService.getLowStockProducts(threshold);
		ResponseMessage responseMessage = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Low stock products", lowStockProducts);

		return ResponseEntity.ok(responseMessage);
	}

	@GetMapping("/orders")
	public ResponseEntity<ResponseMessage> getOrderReport(
			@RequestParam(required = true) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
			@RequestParam(required = true) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

		OrderReportDTO orderReport = reportService.getOrderReport(startDate, endDate);
		ResponseMessage responseMessage = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Order report fetched successfully", orderReport);

		return ResponseEntity.ok(responseMessage);
	}

	@GetMapping("/orders/daily")
	public ResponseEntity<ResponseMessage> getDailyReport(
			@RequestParam(required = true) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
			@RequestParam(required = true) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {

		List<DailyOrderReportDTO> dailyReport = reportService.getDailyReport(startDate, endDate);
		ResponseMessage responseMessage = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Daily order report", dailyReport);

		return ResponseEntity.ok(responseMessage);
	}

}
