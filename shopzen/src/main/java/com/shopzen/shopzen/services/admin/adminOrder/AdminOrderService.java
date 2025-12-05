package com.shopzen.shopzen.services.admin.adminOrder;

import java.util.List;

import com.shopzen.shopzen.dto.AnalyticsResponse;
import com.shopzen.shopzen.dto.OrderDto;

public interface AdminOrderService{
	List<OrderDto> getAllPlacedOrders();
	
	OrderDto changeOrderStatus(Long orderId, String status);
	 AnalyticsResponse calculateAnalytics();



}
