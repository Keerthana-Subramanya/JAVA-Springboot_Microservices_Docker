package com.example.demo.Model;

import java.time.Instant;

public class OrderResponse {
	private long orderId;
	private Instant orderdate;
	private String status;
	private long amount;
	private ProductResponse productResponse;
	private PaymentResponse paymentResponse;
	public PaymentResponse getPaymentResponse() {
		return paymentResponse;
	}
	public void setPaymentResponse(PaymentResponse paymentResponse) {
		this.paymentResponse = paymentResponse;
	}
	public ProductResponse getProductResponse() {
		return productResponse;
	}
	public void setProductResponse(ProductResponse productResponse) {
		this.productResponse = productResponse;
	}
	public long getOrderId() {
		return orderId;
	}
	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}
	public Instant getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(Instant orderdate) {
		this.orderdate = orderdate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public long getAmount() {
		return amount;
	}
	public void setAmount(long amount) {
		this.amount = amount;
	}

}
