package com.shopzen.shopzen.services.customer.review;

import java.io.IOException;

import com.shopzen.shopzen.dto.OrderedProductResponseDto;
import com.shopzen.shopzen.dto.ReviewDto;

public interface ReviewService {
	OrderedProductResponseDto getOrderedtProductDetailsByOrderId(Long orderId);
	 ReviewDto giveReview(ReviewDto reviewDto) throws IOException;

}
