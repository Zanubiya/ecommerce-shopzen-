package com.shopzen.shopzen.services.cart;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.shopzen.shopzen.dto.AddProductInCartDto;
import com.shopzen.shopzen.dto.CartItemsDto;
import com.shopzen.shopzen.dto.OrderDto;
import com.shopzen.shopzen.dto.PlaceOrderDto;

public interface CartService {
	
	 OrderDto getCartByUserId(Long userId);
	 
	 OrderDto applyCoupon(Long userId,String code);
	 OrderDto increaseProductQuantity(AddProductInCartDto addProductInCartDto);
	 OrderDto decreaseProductQuantity(AddProductInCartDto addProductInCartDto);
	 OrderDto placeOrder(PlaceOrderDto placeOrderDto);
	 List<OrderDto> getMyPlacedOrders(Long userId);
	 ResponseEntity<?> addProductToCart(AddProductInCartDto addProductInCartDto);
	 OrderDto searchOrderByTrackingId(UUID trackingId);
}
