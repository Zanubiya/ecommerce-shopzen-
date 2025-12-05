package com.shopzen.shopzen.services.payment;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Value("${razorpay.key}")
    private String razorpayKey;

    @Value("${razorpay.secret}")
    private String razorpaySecret;

    @Override
    public Map<String, Object> createOrder(Long amount) throws Exception {

        RazorpayClient client = new RazorpayClient(razorpayKey, razorpaySecret);

        JSONObject orderReq = new JSONObject();
        orderReq.put("amount", amount * 100);   // in paise
        orderReq.put("currency", "INR");
        orderReq.put("receipt", "txn_" + System.currentTimeMillis());

        Order order = client.orders.create(orderReq);

        Map<String, Object> response = new HashMap<>();
        response.put("orderId", order.get("id"));
        response.put("amount", amount);
        response.put("currency", "INR");
        response.put("key", razorpayKey);

        return response;
    }
}
