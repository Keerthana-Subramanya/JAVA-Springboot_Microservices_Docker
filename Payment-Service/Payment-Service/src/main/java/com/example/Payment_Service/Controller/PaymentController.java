package com.example.Payment_Service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Payment_Service.Model.PaymentRequest;
import com.example.Payment_Service.Model.PaymentResponse;
import com.example.Payment_Service.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	@Autowired
private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<Long>doPayment(@RequestBody PaymentRequest paymentRequest )
	{
		return new ResponseEntity<Long>(paymentService.doPayment(paymentRequest),HttpStatus.OK);		
	}
	@GetMapping("/{id}")
	public ResponseEntity<PaymentResponse>getPayment(@PathVariable("id")long id)
	{
		return new ResponseEntity<PaymentResponse>(paymentService.getPayment(id),HttpStatus.OK);		
	}
}
