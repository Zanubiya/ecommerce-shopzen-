package com.shopzen.shopzen.services.admin.adminOrder;

import java.time.LocalDate;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.hibernate.grammars.hql.HqlParser.CurrentDateFunctionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopzen.shopzen.dto.AnalyticsResponse;
import com.shopzen.shopzen.dto.OrderDto;

import com.shopzen.shopzen.entity.Order1;
import com.shopzen.shopzen.enums.OrderStatus;
import com.shopzen.shopzen.repository.OrderRepository;

@Service
public class AdminOrderServiceImpl implements AdminOrderService {
	
	@Autowired
	private OrderRepository orderRepository;
	
	public List<OrderDto> getAllPlacedOrders(){
		
		List<Order1> orderList = orderRepository.findAllByOrderStatusIn(List.of(OrderStatus.Placed,OrderStatus.Shipped,OrderStatus.Delivered));
		
		return orderList.stream().map(Order1:: getOrderDto).collect(Collectors.toList());	}
	
	public OrderDto changeOrderStatus(Long orderId, String status) {
		Optional<Order1> optionalOrder = orderRepository.findById(orderId);
		
		if(optionalOrder.isPresent()) {
			Order1 order = optionalOrder.get();
			
			
			if(Objects.equals(status, "Shipped")) {
				order.setOrderStatus(OrderStatus.Shipped);
			}else if(Objects.equals(status, "Delivered")){
				order.setOrderStatus(OrderStatus.Delivered);

			}
			
			return orderRepository.save(order).getOrderDto();
		}
		return null;
		
		
	}
	
	public AnalyticsResponse calculateAnalytics() {
		LocalDate currentDate = LocalDate.now();
		LocalDate previousMonthDate = currentDate.minusMonths(1);
		
		Long currentMonthOrders = getTotalOrdersForMonth(currentDate.getMonthValue(), currentDate.getYear());
		Long previousMonthOrders = getTotalOrdersForMonth(previousMonthDate.getMonthValue(), previousMonthDate.getYear());
		
		Long currentMonthEarnings = getTotalEarningsForMonth(currentDate.getMonthValue(), currentDate.getYear());
		Long previousMonthEarnings = getTotalEarningsForMonth(previousMonthDate.getMonthValue(), previousMonthDate.getYear());
		
		Long placed = orderRepository.countByOrderStatus(OrderStatus.Placed);
		Long shipped = orderRepository.countByOrderStatus(OrderStatus.Shipped);
		Long delivered = orderRepository.countByOrderStatus(OrderStatus.Delivered);
		
		return new AnalyticsResponse(placed,shipped,delivered,currentMonthOrders,previousMonthOrders,currentMonthEarnings,previousMonthEarnings);
	
	}
	
	

	public Long  getTotalOrdersForMonth(int month,int year) {
		Calendar calender = Calendar.getInstance();
		calender.set(Calendar.YEAR, year);
		calender.set(Calendar.MONTH, month - 1);
		calender.set(Calendar.DAY_OF_MONTH,1);
		calender.set(Calendar.HOUR_OF_DAY, 0);
		calender.set(Calendar.MINUTE, 0);
		calender.set(Calendar.SECOND, 0);
		
		Date startOfMonth = calender.getTime();
		
		calender.set(Calendar.DAY_OF_MONTH,calender.getActualMaximum(Calendar.DAY_OF_MONTH));
		calender.set(Calendar.HOUR_OF_DAY, 23);
		calender.set(Calendar.MINUTE, 59);
		calender.set(Calendar.SECOND, 59);
		
		Date endOfMonth = calender.getTime();
		
		List<Order1> orders = orderRepository.findByDateBetweenAndOrderStatus(startOfMonth, endOfMonth, OrderStatus.Delivered);
		return (long) orders.size();		
	}
	
	public Long  getTotalEarningsForMonth(int month,int year) {
		Calendar calender = Calendar.getInstance();
		calender.set(Calendar.YEAR, year);
		calender.set(Calendar.MONTH, month - 1);
		calender.set(Calendar.DAY_OF_MONTH,1);
		calender.set(Calendar.HOUR_OF_DAY, 0);
		calender.set(Calendar.MINUTE, 0);
		calender.set(Calendar.SECOND, 0);
		
		Date startOfMonth = calender.getTime();
		
		calender.set(Calendar.DAY_OF_MONTH,calender.getActualMaximum(Calendar.DAY_OF_MONTH));
		calender.set(Calendar.HOUR_OF_DAY, 23);
		calender.set(Calendar.MINUTE, 59);
		calender.set(Calendar.SECOND, 59);
		
		Date endOfMonth = calender.getTime();
		
		List<Order1> orders = orderRepository.findByDateBetweenAndOrderStatus(startOfMonth, endOfMonth, OrderStatus.Delivered);
	    Long sum = 0L;
	    
	    for(Order1 order: orders) {
	    	sum = order.getAmount();
	    }
	  return sum;
	}
	
	

}
