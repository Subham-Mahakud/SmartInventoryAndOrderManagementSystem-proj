package com.product.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.inventory.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
