package com.example.demo.Service;

import java.net.URL;
import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.External.Client.PaymentService;
import com.example.demo.External.Client.ProductService;
import com.example.demo.Model.OrderRequest;
import com.example.demo.Model.OrderResponse;
import com.example.demo.Model.Orders;
import com.example.demo.Model.PaymentRequest;
import com.example.demo.Model.PaymentResponse;
import com.example.demo.Model.ProductResponse;
import com.example.demo.Repo.OrderRepo;




@Service

public class OrderService {
	@Autowired
private OrderRepo orderRepo;
	
	private static final Logger log = LoggerFactory.getLogger(OrderService.class);
@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private ProductService productService;
	@Autowired
	private PaymentService paymentService;
	
	public long placeOrder(OrderRequest orderRequest) {
		// TODO Auto-generated method stub
		//Reduce Quantity
		productService.ReduceQuantity(orderRequest.getProductId(), orderRequest.getQuantity());
		log.info("Reduce Quantity processed successfully");
		log.info("Place order");
		Orders orders=new Orders();
		orders.setAmount(orderRequest.getAmount());
		orders.setOrderStatus("Created");
		orders.setQuantity(orderRequest.getQuantity());
		orders.setProductId(orderRequest.getProductId());
		orders.setOrderDate(Instant.now());
		Orders saveOrders=orderRepo.save(orders);
		log.info("order placed sucessfully");
		
		log.info("calling payment service to complete the payment");
		
		PaymentRequest paymentRequest=new PaymentRequest();
		paymentRequest.setOrderId(orders.getId());
		paymentRequest.setAmount(orderRequest.getAmount());
		paymentRequest.setPaymentMode(orderRequest.getPaymentMode());
		paymentRequest.setReferenceNumber("ABC1234HYU");
		paymentService.doPayment(paymentRequest);
		return saveOrders.getId();
		
	}

	public OrderResponse getOrder(long id) {
		// TODO Auto-generated method stub
		Orders orders=orderRepo.findById(id).orElseThrow(()->new RuntimeException("OrderId not present"));
		OrderResponse orderResponse=new OrderResponse();
		orderResponse.setOrderId(orders.getId());
		orderResponse.setAmount(orders.getAmount());
		orderResponse.setOrderdate(orders.getOrderDate());
		orderResponse.setStatus(orders.getOrderStatus());
		
		Long productId=orders.getProductId();
		

String url = "http://product-service/product/" + productId;

		ProductResponse productResponse=restTemplate.getForObject(url,ProductResponse.class);
				//(url"http://Product-Service/product"+ productId,ProductResponse.class);
		
		orderResponse.setProductResponse(productResponse);
		Long paymentId=orders.getId();
		String url1 = "http://payment-service/payment/" + paymentId;
		PaymentResponse paymentResponse=restTemplate.getForObject(url1, PaymentResponse.class);
		orderResponse.setPaymentResponse(paymentResponse);
		return orderResponse;
	}

}
