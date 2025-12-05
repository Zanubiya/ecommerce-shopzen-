package com.shopzen.shopzen.controller.admin;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.AnalyticsResponse;
import com.shopzen.shopzen.dto.OrderDto;
import com.shopzen.shopzen.services.admin.adminOrder.AdminOrderService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminOrderController {
	
	private AdminOrderService adminOrderService;
	
	public AdminOrderController(AdminOrderService adminOrderService) {
	this.adminOrderService = adminOrderService;
	}
	
	
	@GetMapping("/placedOrders")
	public ResponseEntity<List<OrderDto>> getAllPlacedOrder(){
		return ResponseEntity.ok(adminOrderService.getAllPlacedOrders());
	}

	
	@GetMapping("/order/{orderId}/{status}")
	public ResponseEntity<?> changeOrderStatus(@PathVariable Long orderId,@PathVariable String status){
		OrderDto orderDto = adminOrderService.changeOrderStatus(orderId, status);
		
		
		if(orderDto == null)
			return new ResponseEntity<>("something went wrong",HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(HttpStatus.OK).body(orderDto);
	}

	@GetMapping("/order/analytics")
	public ResponseEntity<AnalyticsResponse> getAnalytics(){
		return ResponseEntity.ok(adminOrderService.calculateAnalytics());
	}

	
}
