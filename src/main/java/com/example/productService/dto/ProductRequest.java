package com.example.productService.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductRequest {

	private int uid;
	private String name;
	private String description;
	private String price;
	
}
