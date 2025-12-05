package com.shopzen.shopzen.dto;

import java.sql.Date;

public class CouponDto {
	
	private Long id;
	
	private String name;
	
	private String code;
	
	private Long discount;
	
	private Date expitationDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Long getDiscount() {
		return discount;
	}

	public void setDiscount(Long discount) {
		this.discount = discount;
	}

	public Date getExpitationDate() {
		return expitationDate;
	}

	public void setExpitationDate(Date expitationDate) {
		this.expitationDate = expitationDate;
	}
	
	
}
