package com.example.productService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.productService.dto.ProductRequest;
import com.example.productService.dto.ProductResponse;
import com.example.productService.model.ProductModel;
import com.example.productService.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {

	@Autowired
	ProductService ps;
	
	
	@Autowired
	RestTemplate rt;
	
	@GetMapping("/employee/{uid}")
	public ResponseEntity<ProductModel> getProductByid(@PathVariable("uid")int uid){
		ProductModel pm=ps.productDataById(uid);
		return ResponseEntity.status(HttpStatus.OK).body(pm);
		
	}
	
	@PostMapping("/createProduct")
	@ResponseStatus(HttpStatus.CREATED)
	public void createProduct(@RequestBody ProductRequest pq) {
		ps.createProduct(pq);
	}
	
	@GetMapping("/getdata")
	@ResponseStatus(HttpStatus.OK)
	public List<ProductResponse> getAllProducts(){
		return ps.getAllProducts();
		
	}
	
	@GetMapping("/data")
	public String Test() {
		String data=rt.getForObject("http://localhost:8081/api/inventory/where", String.class);
		
		return "hyy prabha I'm "+data;
	}
}
