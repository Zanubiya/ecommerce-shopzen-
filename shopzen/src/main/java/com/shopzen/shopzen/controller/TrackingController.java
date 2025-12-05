package com.shopzen.shopzen.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.OrderDto;
import com.shopzen.shopzen.services.cart.CartService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class TrackingController {

	private CartService cartService;
	
	public TrackingController(CartService cartService) {
		this.cartService = cartService;
	}
	
	
	@GetMapping("/order/{trackingId}")
	public ResponseEntity<OrderDto> searchOrderByTrackingId(@PathVariable UUID trackingId){
		OrderDto orderDto = cartService.searchOrderByTrackingId(trackingId);
		if(orderDto == null) return ResponseEntity.notFound().build();
		return  ResponseEntity.ok(orderDto);
		
		
	}
}
