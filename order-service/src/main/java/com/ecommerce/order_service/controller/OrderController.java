package com.ecommerce.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.order_service.client.ProductClient;
import com.ecommerce.order_service.dto.ProductDto;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.service.OrderService;

import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {

	@Autowired
	private ProductClient productClient;
	
	@Autowired
	private OrderService orderService;
	
//	public OrderController() {
//		super();
//	}
//
//	public OrderController(ProductClient productClient, OrderService orderService) {
//		super();
//		this.productClient = productClient;
//		this.orderService = orderService;
//	}

	@GetMapping("/product/{id}")
	public ProductDto getProductDetails(@PathVariable("id") Long id) {
		return productClient.getProduct(id);
	}
	
	@PostMapping("/order")
	public ResponseEntity<Order> createOrder(@RequestParam @Min(value = 1, message = "Product ID must be greater than 0") Long productId, 
										@RequestParam @Min(value = 1, message = "Quantity must be at least 1") Integer quantiy) {
		Order order= orderService.createOrder(productId, quantiy);
		return ResponseEntity.status(HttpStatus.CREATED).body(order);
	}
	
	@GetMapping("/order/{id}")
	public ResponseEntity<Order> getOrder(@PathVariable("id") Long id) {
		Order order= orderService.getOrder(id);
		return ResponseEntity.ok(order);
	}
	
	@GetMapping("/order")
	public ResponseEntity<List<Order>> getAllOrder(){
		List<Order> orderList= orderService.getAllOrder();
		return ResponseEntity.ok(orderList);
	}
	
	@PutMapping("/{orderid}/status")
	public ResponseEntity<Order > updateOrderStatus(@PathVariable Long orderid, @RequestParam String status) {
		Order order= orderService.updateOrderStatus(orderid,status);
		return ResponseEntity.ok(order);
	}
	
	@DeleteMapping("/{orderid}")
	public ResponseEntity<String> deleteOrder(@PathVariable Long orderid) {
		orderService.deleteOrder(orderid);
		return ResponseEntity.ok("Order Deleted Successfully");
	}
}
