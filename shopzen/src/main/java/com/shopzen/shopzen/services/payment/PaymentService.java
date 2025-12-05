package com.shopzen.shopzen.services.payment;

import java.util.Map;


import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.enums.PaymentMethod;



public interface PaymentService {    
	Map<String, Object> createOrder(Long amount) throws Exception;
	
 

}
