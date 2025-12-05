package com.shopzen.shopzen.controller.customer.cart;

import java.util.List;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.AddProductInCartDto;
import com.shopzen.shopzen.dto.CartItemsDto;
import com.shopzen.shopzen.dto.OrderDto;
import com.shopzen.shopzen.dto.PlaceOrderDto;
import com.shopzen.shopzen.exception.ValidationException;
import com.shopzen.shopzen.services.cart.CartService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")

public class CartController {
	
	private final CartService cartService;
	
	public CartController(CartService cartService) {
		this.cartService = cartService;
	}
	
	
	@PostMapping("/cart")
	public ResponseEntity<?> addProductToCart(@RequestBody AddProductInCartDto addproductcartDto){
		
		return cartService.addProductToCart(addproductcartDto);
		
		
	}
	
	
	@GetMapping("/cart/{userId}")
	public ResponseEntity<?> getCartByUserId(@PathVariable Long userId){
		OrderDto orderDto = cartService.getCartByUserId(userId);
		
		return ResponseEntity.status(HttpStatus.OK).body(orderDto);
		
		
	}
	
	
	@GetMapping("/coupon/{userId}/{code}")
	public ResponseEntity<?> applyCoupon(@PathVariable Long userId,@PathVariable String code){
		try {
			OrderDto orderDto = cartService.applyCoupon(userId, code);
			return ResponseEntity.ok(orderDto);
		}catch(ValidationException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
		
	}
	
	
	@PostMapping("/addition")
	public ResponseEntity<OrderDto> IncreaseProductQuantity(@RequestBody AddProductInCartDto addProductInCartDto){
		
		return ResponseEntity.status(HttpStatus.CREATED).body(cartService.increaseProductQuantity(addProductInCartDto));
		
		
	}
	
	@PostMapping("/subtraction")
	public ResponseEntity<OrderDto> decreaseProductQuantity(@RequestBody AddProductInCartDto addProductInCartDto){
		
		return ResponseEntity.status(HttpStatus.CREATED).body(cartService.decreaseProductQuantity(addProductInCartDto));
		
		
	}
	
	
	@PostMapping("/placeorder")
	public ResponseEntity<OrderDto> placeOrder(@RequestBody PlaceOrderDto placeOrderDto){
		
		return ResponseEntity.status(HttpStatus.CREATED).body(cartService.placeOrder(placeOrderDto));
		
		
	}
	
	
	@GetMapping("/myOrders/{userId}")
	public ResponseEntity<List<OrderDto>> getMyPlacedOrders(@PathVariable Long userId){
		return ResponseEntity.ok(cartService.getMyPlacedOrders(userId));
		
	}
	



}
