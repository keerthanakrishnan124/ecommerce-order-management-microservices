package com.ecommerce.product_service.service;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.product_service.dto.ProductDto;


@Service
public class ProductService {
	
	public ProductDto getProduct(Long id) {
		
		if(id==101L) {
			return new ProductDto(101L,"SAMSUNG ",new BigDecimal(42000));
		}
		
		throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Produc not found");
		
	}

}
