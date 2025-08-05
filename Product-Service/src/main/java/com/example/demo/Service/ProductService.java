package com.example.demo.Service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Exception.ProductServiceCustomException;
import com.example.demo.Model.Product;
import com.example.demo.Model.ProductRequest;
import com.example.demo.Model.ProductResponse;
import com.example.demo.Repo.ProductRepo;


@Service
public class ProductService {
@Autowired
	private ProductRepo productRepo;
private static final Logger log=LoggerFactory.getLogger(ProductService.class);

	public Long addProduct(ProductRequest productRequest) {
		Product product = new Product();
		product.setProductName(productRequest.getProductName());
		product.setPrice(productRequest.getPrice());
		product.setQuantity(productRequest.getQuantity());
		Product saveProduct=productRepo.save(product);
		log.info("product addedd");
		return saveProduct.getId();
	}

	public ProductResponse getProductById(Long id) {
		Product product = productRepo.findById(id).orElseThrow(()->new ProductServiceCustomException("Given productid not found in DB","ID_NOT_FOUND"));
		ProductResponse productResponse=new ProductResponse();
		productResponse.setProductName(product.getProductName());
		productResponse.setPrice(product.getPrice());
		productResponse.setQuantity(product.getQuantity());
		
		return productResponse;
		// TODO Auto-generated method stub
		
	}

	public void ReduceQuantity(long id, long quantity) {
		// TODO Auto-generated method stub
		
		Product product = productRepo.findById(id).orElseThrow(()->new ProductServiceCustomException("Given productid not found in DB","ID_NOT_FOUND"));
	     if (product.getQuantity()<quantity)
	     {
	    	 throw new ProductServiceCustomException("product quantity is less than ordered quantity","INSUFFICIENT PRODUCT QUANTITY");
	     }
	     product.setQuantity(product.getQuantity()-quantity);
	productRepo.save(product);
	
	
	
	}

}
