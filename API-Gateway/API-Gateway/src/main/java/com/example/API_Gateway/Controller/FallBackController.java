package com.example.API_Gateway.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallBackController {

    @GetMapping("/order/fallback")
    public String orderServiceFallBack() {
        return "Order-Service is down";
    }

    @GetMapping("/payment/fallback")
    public String paymentServiceFallBack() {
        return "Payment-Service is down";
    }


@RequestMapping("/product/fallback")
 public String productServiceFallBack() {
 return "Product-Service is down";
    }
   
}



