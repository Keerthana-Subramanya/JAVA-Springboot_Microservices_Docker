package com.example.demo.Model;

import jakarta.persistence.Column;

public class ProductResponse {
	long id;
	
	String productName;
	
	long price;
	
	long quantity;

	

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Long getPrice() {
		return price;
	}

	public void setPrice(Long price) {
		this.price = price;
	}

	public Long getQuantity() {
		return quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}
	

}
