package com.shopzen.shopzen.controller.admin;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopzen.shopzen.entity.Coupon;
import com.shopzen.shopzen.exception.ValidationException;
import com.shopzen.shopzen.services.admin.coupon.AdminCouponService;

@RestController
@RequestMapping("/api/admin/coupons")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminCouponController {
	
	private final AdminCouponService adminCouponService;
	
	public AdminCouponController(AdminCouponService adminCouponService) {
		this.adminCouponService=adminCouponService;
	}
	
	@PostMapping
	public ResponseEntity<?> createCoupon(@RequestBody Coupon coupon){
		try{
			Coupon createdCoupon = adminCouponService.createCoupon(coupon);
			
			return ResponseEntity.ok(createdCoupon);
			
		}catch (ValidationException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
	}
	
	@GetMapping
	public ResponseEntity<List<Coupon>> getAllCoupon(){
		
		return ResponseEntity.ok(adminCouponService.getAllCoupons());
	}
	

}
