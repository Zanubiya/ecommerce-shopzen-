package com.shopzen.shopzen.services.admin.coupon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.BeanDefinitionValidationException;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.entity.Coupon;
import com.shopzen.shopzen.exception.ValidationException;
import com.shopzen.shopzen.repository.CouponRepository;

@Service
public class AdminCouponServiceImpl implements AdminCouponService{
	
  
	private final CouponRepository couponRepository;
	public AdminCouponServiceImpl(CouponRepository couponRepository) {
		this.couponRepository=couponRepository;
	}
	

	
	public Coupon createCoupon(Coupon coupon) {
		if(couponRepository.existsByCode(coupon.getCode())) {
			throw new ValidationException("coupon already exists");	
			}
		  return couponRepository.save(coupon);
		
	}
	
	public List<Coupon> getAllCoupons(){
		return couponRepository.findAll();		
	}
	

}