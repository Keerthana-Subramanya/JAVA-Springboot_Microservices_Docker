package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.OrderRequest;
import com.example.demo.Model.OrderResponse;
import com.example.demo.Service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
@Autowired
	private OrderService orderService;


@PostMapping("/place-order")
public ResponseEntity<Long>placeOrder(@RequestBody OrderRequest orderRequest)
{
	return new ResponseEntity<Long>(orderService.placeOrder(orderRequest),HttpStatus.CREATED);
}
@GetMapping("/{id}")
public ResponseEntity<OrderResponse>getOrder(@PathVariable("id")long id)

{
	return new ResponseEntity<OrderResponse>(orderService.getOrder(id),HttpStatus.OK);
}

}
