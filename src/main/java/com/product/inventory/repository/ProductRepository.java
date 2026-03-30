package com.product.inventory.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.product.inventory.entity.Product;

import jakarta.persistence.LockModeType;

public interface ProductRepository extends JpaRepository<Product, Long> {

	// used to have concurrent modification on DB
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT p FROM Product p WHERE p.id IN :ids")
	List<Product> findAllByIdForUpdate(List<Long> ids);

	// Fetch products with stock <= threshold
	@Query("SELECT p FROM Product p WHERE p.stock <= :threshold")
	List<Product> findLowStockProducts(@Param("threshold") int threshold);
}
