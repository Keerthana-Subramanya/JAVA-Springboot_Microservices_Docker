package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.ProductRequest;
import com.example.demo.Model.ProductResponse;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	@Autowired
private ProductService productService;
	@PostMapping
	public ResponseEntity<Long> addProduct(@RequestBody ProductRequest productRequest)
	{
		return new ResponseEntity<Long>(productService.addProduct(productRequest),HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable("id") long id)
	{
		
		return new ResponseEntity<ProductResponse>(productService.getProductById(id),HttpStatus.OK);
	}
	
	@PutMapping("/reduceQuantity/{id}")
	public ResponseEntity<Void> ReduceQuantity(@PathVariable("id")long id,@RequestParam("quantity") long quantity)
	{
		productService.ReduceQuantity(id,quantity);
		return new ResponseEntity<Void> (HttpStatus.OK);
		
	}
}
