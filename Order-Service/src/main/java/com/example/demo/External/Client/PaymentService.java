package com.example.demo.External.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.Model.PaymentRequest;



@FeignClient(name="Payment-Service/payment")
public interface PaymentService {
	@PostMapping
	public ResponseEntity<Long>doPayment(@RequestBody PaymentRequest paymentRequest);
}
