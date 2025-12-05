package com.shopzen.shopzen.services.cart;

import java.util.Collections;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.AddProductInCartDto;
import com.shopzen.shopzen.dto.CartItemsDto;
import com.shopzen.shopzen.dto.OrderDto;
import com.shopzen.shopzen.dto.PlaceOrderDto;
import com.shopzen.shopzen.entity.CartItems;
import com.shopzen.shopzen.entity.Coupon;

import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.entity.Product;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.enums.OrderStatus;
import com.shopzen.shopzen.exception.ValidationException;
import com.shopzen.shopzen.repository.CartItemRepository;
import com.shopzen.shopzen.repository.CouponRepository;
import com.shopzen.shopzen.repository.OrderRepository;
import com.shopzen.shopzen.repository.ProductRepository;
import com.shopzen.shopzen.repository.UserRepository;
@Service
public class CartServiceImpl implements CartService{
    
	@Autowired
	private OrderRepository orderRepository;
	
	
	@Autowired
	private UserRepository userRepository;
	
	
	@Autowired
	private CartItemRepository cartItemRepository;
	
	
	@Autowired
	private ProductRepository productRepository;

    @Autowired 
    private CouponRepository couponRepository;
	
    public ResponseEntity<?> addProductToCart(AddProductInCartDto addProductInCartDto) {
        
        Optional<User> optionalUser = userRepository.findById(addProductInCartDto.getUserId());
        Optional<Product> optionalProduct = productRepository.findById(addProductInCartDto.getProductId());

        if (optionalUser.isEmpty() || optionalProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User or Product not found");
        }

        User user = optionalUser.get();
        Product product = optionalProduct.get();
        
        // 1. Find or create active order
        Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(
            addProductInCartDto.getUserId(), OrderStatus.Pending);
        
        if(activeOrder == null) {
            activeOrder = new Order1();
            activeOrder.setUser(user);
            activeOrder.setOrderStatus(OrderStatus.Pending);
            activeOrder.setDate(new Date());
            activeOrder.setAmount(0L);
            activeOrder.setTotalAmount(0L);
            activeOrder.setDiscount(0L);
            activeOrder = orderRepository.save(activeOrder);
        }
        
        // 2. Check if product already exists in cart - USE THIS INSTEAD
        Optional<CartItems> optionalCartItems = cartItemRepository.findByProductIdAndOrderIdAndUserId(
            addProductInCartDto.getProductId(), 
            activeOrder.getId(), 
            addProductInCartDto.getUserId()
        );

        if(optionalCartItems.isPresent()) {
            // Product already in cart - increase quantity instead of creating duplicate
            CartItems existingCartItem = optionalCartItems.get();
            existingCartItem.setQuantity(existingCartItem.getQuantity()+1);
            
            // Update order amounts
            activeOrder.setTotalAmount(activeOrder.getTotalAmount() + existingCartItem.getPrice());
            activeOrder.setAmount(activeOrder.getAmount() + existingCartItem.getPrice());
            
            CartItems updatedCart = cartItemRepository.save(existingCartItem);
            orderRepository.save(activeOrder);
            
            return ResponseEntity.status(HttpStatus.OK).body(updatedCart);
        } else {
            // Product not in cart - create new cart item
            CartItems cart = new CartItems();
            cart.setProduct(optionalProduct.get());
            cart.setPrice(optionalProduct.get().getPrice());
            cart.setQuantity(1L);
            cart.setUser(optionalUser.get());
            cart.setOrder(activeOrder);
            
            CartItems updatedCart = cartItemRepository.save(cart);
            
            activeOrder.setTotalAmount(activeOrder.getTotalAmount() + cart.getPrice());
            activeOrder.setAmount(activeOrder.getAmount() + cart.getPrice());
            activeOrder.getCartItems().add(cart);
            
            orderRepository.save(activeOrder);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(updatedCart);
        }
    }
	           
	    
	 
	 
	 public OrderDto getCartByUserId(Long userId) {
           Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(userId, OrderStatus.Pending);
           

           if (activeOrder == null) {
               throw new ValidationException("No active order found for this user");

              
           }
           
           System.out.println("🔍 === BACKEND: CART ITEMS DEBUG ===");
           System.out.println("🔍 Number of cart items: " + activeOrder.getCartItems().size());
           activeOrder.getCartItems().forEach(cartItem -> {
               System.out.println("🔍 Cart Item ID: " + cartItem.getId());
               System.out.println("🔍 Product ID from entity: " + cartItem.getProduct().getId());
               System.out.println("🔍 Product Name: " + cartItem.getProduct().getName());
               
               CartItemsDto dto = cartItem.getCartDto();
               System.out.println("🔍 DTO Product ID: " + dto.getProductId());
               System.out.println("🔍 DTO Product Name: " + dto.getProductName());
           });
           System.out.println("🔍 === END BACKEND DEBUG ===");
           List<CartItemsDto> cartItemsDtoList = activeOrder.getCartItems().stream().map(CartItems::getCartDto).collect(Collectors.toList());
  		 
           
           OrderDto orderDto = new OrderDto();
           
          
           orderDto.setAmount(activeOrder.getAmount());
           orderDto.setId(activeOrder.getId());
           orderDto.setOrderStatus(activeOrder.getOrderStatus());
           orderDto.setDiscount(activeOrder.getDiscount());
           orderDto.setTotalAmount(activeOrder.getTotalAmount());
           orderDto.setCartItems(cartItemsDtoList);
           
           if(activeOrder.getCoupon() != null) {
        	   orderDto.setCouponName(activeOrder.getCoupon().getName());
           }else {
        	   orderDto.setCouponName("No Coupon Applied");
           }
           return orderDto;
           
           
           
	 }
	 
	 public OrderDto applyCoupon(Long userId,String code) {
		 Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(userId, OrderStatus.Pending);

		 Coupon coupon= couponRepository.findByCode(code).orElseThrow(()-> new ValidationException("coupon not found"));
		 
		 if(couponIsExpired(coupon)) {
			 throw new ValidationException("coupon has expired");
		 }
		 
		 double discountAmount = ((coupon.getDiscount() / 100.0) * activeOrder.getTotalAmount());
		 double netAmount = activeOrder.getTotalAmount() - discountAmount;
		 
		 activeOrder.setAmount((long) netAmount);
		 activeOrder.setDiscount((long) discountAmount);
		 activeOrder.setCoupon(coupon);
		 
		 orderRepository.save(activeOrder);
		 return activeOrder.getOrderDto();
		 
	 }
	 
	private boolean couponIsExpired(Coupon coupon) {
		 Date currentdate = new Date();
		 Date expirationDate = coupon.getExpirationDate();
		 
		 return expirationDate != null && currentdate.after(expirationDate);
		 
		 
	 }
	public OrderDto increaseProductQuantity(AddProductInCartDto addProductInCartDto) {
		
	    System.out.println("🔍 === DECREASE QUANTITY START ===");
	    System.out.println("🔍 Received DTO: " + addProductInCartDto);
	    
	    // Add null validation
	    if (addProductInCartDto == null) {
	        System.out.println("❌ DTO IS NULL!");
	        throw new ValidationException("Request body cannot be null");
	    }
		 Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(addProductInCartDto.getUserId(), OrderStatus.Pending);
		 Optional<Product> optionalProduct = productRepository.findById(addProductInCartDto.getProductId());
		 
		 Optional<CartItems> optionalCartItems = cartItemRepository.findByProductIdAndOrderIdAndUserId(addProductInCartDto.getProductId(),
				 activeOrder.getId(), addProductInCartDto.getUserId());
		 
		 if(optionalProduct.isPresent() && optionalCartItems.isPresent()) {
			 CartItems cartItem = optionalCartItems.get();
			 Product product = optionalProduct.get();
			 
			 activeOrder.setAmount(activeOrder.getAmount() + product.getPrice());
			 activeOrder.setTotalAmount(activeOrder.getTotalAmount() +product.getPrice());
			 
			 cartItem.setQuantity(cartItem.getQuantity() + 1);
			 
			 if(activeOrder.getCoupon() != null) {
				 double discountAmount = ((activeOrder.getCoupon().getDiscount() / 100.0) * activeOrder.getTotalAmount());
				 double netAmount = activeOrder.getTotalAmount() - discountAmount;
				 
				 activeOrder.setAmount((long) netAmount);
				 activeOrder.setDiscount((long) discountAmount);
				 
			 }
			 
			 cartItemRepository.save(cartItem);
			 orderRepository.save(activeOrder);
			 
			 return activeOrder.getOrderDto();
			 
			 
		 }
         return null;
		
	}
     
	

	
	public OrderDto decreaseProductQuantity(AddProductInCartDto addProductInCartDto) {
		
	    System.out.println("🔍 === DECREASE QUANTITY START ===");
	    System.out.println("🔍 Received DTO: " + addProductInCartDto);
	    
	    // Add null validation
	    if (addProductInCartDto == null) {
	        System.out.println("❌ DTO IS NULL!");
	        throw new ValidationException("Request body cannot be null");
	    }
		 Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(addProductInCartDto.getUserId(), OrderStatus.Pending);
		 Optional<Product> optionalProduct = productRepository.findById(addProductInCartDto.getProductId());
		 
		 Optional<CartItems> optionalCartItems = cartItemRepository.findByProductIdAndOrderIdAndUserId(addProductInCartDto.getProductId(),
				 activeOrder.getId(), addProductInCartDto.getUserId());
		 
		 if(optionalProduct.isPresent() && optionalCartItems.isPresent()) {
			 CartItems cartItem = optionalCartItems.get();
			 Product product = optionalProduct.get();
			 
			 long newQuantity = cartItem.getQuantity() - 1;
			 if (newQuantity <= 0) {
				    // Remove the item from cart
				    cartItemRepository.delete(cartItem);

				    // Update order totalAmount and amount
				    activeOrder.setTotalAmount(activeOrder.getTotalAmount() - cartItem.getPrice());
				    activeOrder.setAmount(activeOrder.getAmount() - cartItem.getPrice());
				} else {
					 cartItem.setQuantity(newQuantity);
				}
			 
			 activeOrder.setAmount(activeOrder.getAmount() - product.getPrice());
			 activeOrder.setTotalAmount(activeOrder.getTotalAmount() - product.getPrice());
			 
			 cartItem.setQuantity(cartItem.getQuantity() - 1);
			 
			 if(activeOrder.getCoupon() != null) {
				 double discountAmount = ((activeOrder.getCoupon().getDiscount() / 100.0) * activeOrder.getTotalAmount());
				 double netAmount = activeOrder.getTotalAmount() - discountAmount;
				 
				 activeOrder.setAmount((long) netAmount);
				 activeOrder.setDiscount((long) discountAmount);
				 
			 }
			 
			 cartItemRepository.save(cartItem);
			 orderRepository.save(activeOrder);
			 
			 return activeOrder.getOrderDto();
			 
			 
		 }
         return null;
		
	}
	 
	public OrderDto placeOrder(PlaceOrderDto placeOrderDto) {
		 Order1 activeOrder = orderRepository.findByUserIdAndOrderStatus(placeOrderDto.getUserId(), OrderStatus.Pending);
		 Optional<User> optionalUser = userRepository.findById(placeOrderDto.getUserId());
		 
		 if(optionalUser.isPresent()) {
			 activeOrder.setOrderDescription(placeOrderDto.getOrderDescription());
			 activeOrder.setAddress(placeOrderDto.getAddress());
			 activeOrder.setDate(new Date());
			 activeOrder.setOrderStatus(OrderStatus.Placed);
			 activeOrder.setTrackingId(UUID.randomUUID());
			 activeOrder.setPaymentMethod(placeOrderDto.getPaymentMethod());
			 
			 orderRepository.save(activeOrder);
			 
		     Order1 order = new Order1();
		        order.setAmount(0L);
		        order.setTotalAmount(0L);
		        order.setDiscount(0L);
		        order.setUser(optionalUser.get());
		        order.setOrderStatus(OrderStatus.Pending);
		        orderRepository.save(order);
			 
		        return activeOrder.getOrderDto();
			 
			 
		 }
		 
		return null;
	}
	
	
	public List<OrderDto> getMyPlacedOrders(Long userId){
		
		return orderRepository.findByUserIdAndOrderStatusIn(userId,
				List.of(OrderStatus.Placed,OrderStatus.Shipped,OrderStatus.Delivered)).stream().map(Order1:: getOrderDto).collect(Collectors.toList());
		
		
	}
	
	public OrderDto searchOrderByTrackingId(UUID trackingId) {
		return  orderRepository.findByTrackingId(trackingId).map(Order1:: getOrderDto).orElse(null);
		
	    
	}







	
		
	}
	


