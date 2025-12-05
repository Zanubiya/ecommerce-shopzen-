package com.shopzen.shopzen.controller.customer;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.dto.OrderedProductResponseDto;
import com.shopzen.shopzen.dto.ReviewDto;
import com.shopzen.shopzen.services.customer.review.ReviewService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class ReviewController {
	
	private ReviewService reviewService;
	
	public ReviewController(ReviewService reviewService) {
		this.reviewService = reviewService;
	}
    
	
	@GetMapping("/ordered-product/{orderId}")
	public ResponseEntity<OrderedProductResponseDto> getOrderedProductDetailsByOrderId(@PathVariable Long orderId){
		return  ResponseEntity.ok(reviewService.getOrderedtProductDetailsByOrderId(orderId));
		
	}
	
	
	@PostMapping("/review")
	public ResponseEntity<?> giveReview(@ModelAttribute ReviewDto reviewDto) throws IOException{
		ReviewDto reviewdto1 = reviewService.giveReview(reviewDto);
		if(reviewdto1 == null) 
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong ");
		return ResponseEntity.status(HttpStatus.CREATED).body(reviewdto1);
		
	}
}
