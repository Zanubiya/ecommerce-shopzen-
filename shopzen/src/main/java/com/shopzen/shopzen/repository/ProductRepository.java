package com.shopzen.shopzen.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopzen.shopzen.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	List<Product>findAllByNameContaining(String title);

}
