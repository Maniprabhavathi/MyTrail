package com.example.productService.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProductResponse {

	
	private String name;
	private String description;
	private String price;
	
}

