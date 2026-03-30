package com.product.inventory.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.product.inventory.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	@Query("SELECT COUNT(o) FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
	Long countTotalOrders(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

	@Query("SELECT SUM(o.totalPrice) FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
	BigDecimal sumTotalOrders(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

	@Query(value = "SELECT DATE(o.order_date) AS order_date, COUNT(*) AS total_orders, SUM(o.total_price) AS total_revenue FROM orders o WHERE o.order_date BETWEEN :startDate AND :endDate GROUP BY DATE(o.order_date) ORDER BY DATE(o.order_date)", nativeQuery = true)
	List<Object[]> getDailyReport(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
