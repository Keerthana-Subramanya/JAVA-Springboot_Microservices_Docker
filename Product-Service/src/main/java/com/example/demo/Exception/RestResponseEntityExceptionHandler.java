package com.example.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.example.demo.Model.ErrrorResponse;
@ControllerAdvice
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(ProductServiceCustomException.class)
	public ResponseEntity<ErrrorResponse> HandleException(ProductServiceCustomException exception)
	{
		
		
	ErrrorResponse errrorResponse=new ErrrorResponse();
	errrorResponse.setErrorMessage(exception.message);
	errrorResponse.setErrorCode(exception.error_code);
	return new ResponseEntity<ErrrorResponse>(errrorResponse,HttpStatus.OK);
	
	}

}
