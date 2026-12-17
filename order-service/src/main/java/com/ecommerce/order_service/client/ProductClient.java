package com.ecommerce.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecommerce.order_service.dto.ProductDto;

@FeignClient(
name="product-service",
url="${product.service.url}"
)
public interface ProductClient {

	@GetMapping("/api/products/{id}")
	ProductDto getProduct(@PathVariable Long id);
}
