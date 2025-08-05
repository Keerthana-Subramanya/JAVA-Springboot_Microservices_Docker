package com.example.demo.Exception;

public class ProductServiceCustomException extends RuntimeException{
	String error_code;
	String message;
	public ProductServiceCustomException(String message,String error_code)
	{
		this.message=message;
		this.error_code=error_code;
	}

}
