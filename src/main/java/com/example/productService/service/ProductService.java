package com.example.productService.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.productService.dto.ProductRequest;
import com.example.productService.dto.ProductResponse;
import com.example.productService.model.ProductModel;
import com.example.productService.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@RequestMapping
@Slf4j
public class ProductService {

	@Autowired
	ProductRepository pdr;
	
	@Autowired
	ModelMapper mm;
	
	public void createProduct(ProductRequest pr) {
		ProductModel pm=ProductModel.builder()
				          .uid(pr.getUid())
				          .name(pr.getName())
				          .description(pr.getDescription())
				          .price(pr.getPrice())
				          .build();
		
		pdr.save(pm);
		log.info("product {} is saved" , pm.getId());
		
	}

	public List<ProductResponse> getAllProducts() {
		return pdr.findAll().stream().map(p->mapToProductResponse(p)).collect(Collectors.toList());
	}
	
	private ProductResponse mapToProductResponse(ProductModel p) {
		return  ProductResponse.builder()
				.name(p.getName())
				.description(p.getDescription())
				.price(p.getPrice())
				.build();
		
	}
	
	public ProductModel productDataById(int uid) {
		
	ProductModel pm=	pdr.findProductById(uid);
	ProductModel upm=mm.map(pm, ProductModel.class);
	return upm;
	}
	
	
	
	
}
