package com.shopzen.shopzen.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopzen.shopzen.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
	 Optional<Payment> findByOrderId(Long orderId);

}
