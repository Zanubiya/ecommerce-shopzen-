package com.shopzen.shopzen.services.customer.review;

import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.RequestToViewNameTranslator;

import com.shopzen.shopzen.dto.OrderedProductResponseDto;
import com.shopzen.shopzen.dto.ProductDto;
import com.shopzen.shopzen.dto.ReviewDto;
import com.shopzen.shopzen.entity.CartItems;

import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.entity.Product;
import com.shopzen.shopzen.entity.Review;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.repository.OrderRepository;
import com.shopzen.shopzen.repository.ProductRepository;
import com.shopzen.shopzen.repository.ReviewRepository;
import com.shopzen.shopzen.repository.UserRepository;


@Service
public class ReviewServiceImpl implements ReviewService {
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	
	@Autowired
	private UserRepository userRepository;
	
	
	@Autowired
	private ReviewRepository reviewRepository;
	
	
	public OrderedProductResponseDto getOrderedtProductDetailsByOrderId(Long orderId) {
		Optional<Order1> optionalOrder = orderRepository.findById(orderId);
		OrderedProductResponseDto orderedProductResponseDto = new OrderedProductResponseDto();
		if(optionalOrder.isPresent()) {
			orderedProductResponseDto.setOrderAmount(optionalOrder.get().getAmount());
			 
			List<ProductDto> productDtoList = new ArrayList<>();
					
			for(CartItems cartItems: optionalOrder.get().getCartItems()) {
				ProductDto productDto = new ProductDto();
				productDto.setId(cartItems.getProduct().getId());
				productDto.setId(cartItems.getProduct().getId());
				productDto.setName(cartItems.getProduct().getName());
				productDto.setPrice(cartItems.getPrice());
				productDto.setQuantity(cartItems.getQuantity());
				
				productDto.setByteImg(cartItems.getProduct().getImg());
				
				
				productDtoList.add(productDto);
				
			}
			
			orderedProductResponseDto.setProductDtoList(productDtoList);
			
		}
		return orderedProductResponseDto;
		
		
	}
	
	public ReviewDto giveReview(ReviewDto reviewDto) throws IOException {
		Optional<Product> optionalProduct = productRepository.findById(reviewDto.getProductId());
				Optional<User> optionalUser = userRepository.findById(reviewDto.getUserId());
				
				if(optionalProduct.isPresent() && optionalUser.isPresent()) {
					Review review = new Review();
					review.setRating(reviewDto.getRating());
					review.setDescription(reviewDto.getDescription());
					review.setUser(optionalUser.get());
					review.setProduct(optionalProduct.get());
					review.setImg(reviewDto.getImg().getBytes());
					
					return reviewRepository.save(review).getDto();
					
					
					
				}
				return null;
	}


}
