  package com.shopzen.shopzen.repository;


import java.util.Date;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.enums.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order1, Long> {
	Order1 findByUserIdAndOrderStatus(Long userId, OrderStatus orderStatus);
	
	List<Order1> findAllByOrderStatusIn(List<OrderStatus> orderStatusList);
	List<Order1> findByUserIdAndOrderStatusIn(Long userId, List<OrderStatus> orderStatus);
	Optional<Order1> findByTrackingId(UUID trackingId);

	List<Order1> findByDateBetweenAndOrderStatus(Date startOfMonth,Date endOfMonth,OrderStatus status);
	
	Long countByOrderStatus(OrderStatus status);
}
