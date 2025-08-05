package com.example.Payment_Service.Service;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Payment_Service.Model.PaymentDetails;
import com.example.Payment_Service.Model.PaymentRequest;
import com.example.Payment_Service.Model.PaymentResponse;
import com.example.Payment_Service.Repo.PaymentRepo;

@Service
public class PaymentService {
	private static final Logger log=LoggerFactory.getLogger(PaymentService.class);
	
	@Autowired
private PaymentRepo paymentRepo;
	public long doPayment(PaymentRequest paymentRequest) {
		// TODO Auto-generated method stub
		
		PaymentDetails paymentDetails=new PaymentDetails();
		paymentDetails.setOrderId(paymentRequest.getOrderId());
		paymentDetails.setAmount(paymentRequest.getAmount());
		paymentDetails.setPaymentDate(Instant.now());
		paymentDetails.setPaymentMode(paymentRequest.getPaymentMode().name());
		paymentDetails.setPaymentStatus("PAYMENT-SUCCESS");
		paymentDetails.setReferenceNumber(paymentRequest.getReferenceNumber());
		paymentRepo.save(paymentDetails);
		log.info("Payment done successfully");
		return paymentDetails.getId();
		}
	public PaymentResponse getPayment(long id) {
		// TODO Auto-generated method stub
		
	PaymentDetails paymentDetails=paymentRepo.findById(id).orElseThrow(()->new RuntimeException("paymentId not present"));
	PaymentResponse paymentResponse=new PaymentResponse();
	paymentResponse.setOrderId(paymentDetails.getOrderId());
	paymentResponse.setAmount(paymentDetails.getAmount());
	paymentResponse.setPaymentDate(paymentDetails.getPaymentDate());
	paymentResponse.setPaymentMode(paymentDetails.getPaymentMode());
	paymentResponse.setStatus(paymentDetails.getPaymentStatus());
	return paymentResponse;
	}

}
