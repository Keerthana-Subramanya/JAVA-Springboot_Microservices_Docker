package com.example.demo.Model;

import jakarta.persistence.Id;

public class OrderRequest {
	private long productId;
	private long amount;
	private long quantity;
 private PaymentMode paymentMode;

public long getProductId() {
	return productId;
}
public void setProductId(long productId) {
	this.productId = productId;
}
public long getAmount() {
	return amount;
}
public void setAmount(long amount) {
	this.amount = amount;
}
public long getQuantity() {
	return quantity;
}
public void setQuantity(long quantity) {
	this.quantity = quantity;
}
public PaymentMode getPaymentMode() {
	return paymentMode;
}
public void setPaymentMode(PaymentMode paymentMode) {
	this.paymentMode = paymentMode;
}
 
}
