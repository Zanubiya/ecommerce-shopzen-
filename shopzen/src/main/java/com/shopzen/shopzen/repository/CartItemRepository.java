package com.shopzen.shopzen.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopzen.shopzen.entity.CartItems;

@Repository
public interface CartItemRepository extends JpaRepository<CartItems, Long> {
	
	Optional<CartItems> findByProductIdAndOrderIdAndUserId(Long productId, Long orderId, Long userId );

}
