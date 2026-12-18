package com.ecommerce.order_service.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.order_service.client.ProductClient;
import com.ecommerce.order_service.dto.ProductDto;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.exception.OrderNotFoundException;
import com.ecommerce.order_service.repository.OrderRepository;

@Service
public class OrderService {

	
	private final OrderRepository orderRepository;
	
	private final ProductClient productClient;

	public OrderService(OrderRepository orderRepository, ProductClient productClient) {
		super();
		this.orderRepository = orderRepository;
		this.productClient = productClient;
	}
	
	public Order createOrder(Long productId,Integer quantity) {
		ProductDto product=productClient.getProduct(productId);
		
		BigDecimal totalAmount=product.getPrice().multiply(BigDecimal.valueOf(quantity));
		
		Order order=new Order();
		
		order.setProductId(productId);
		order.setProductName(product.getName());
		order.setPrice(product.getPrice());
		order.setTotalAmount(totalAmount);
		order.setQuantity(quantity);
		order.setStatus("CREATED");
		
		return orderRepository.save(order);
	}

	public Order getOrder(Long id) {
		return orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found with ID: "+id));
	}

	public List<Order> getAllOrder() {
		return orderRepository.findAll();
	}

	public Order updateOrderStatus(Long id, String status) {
		Order order=orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found for id: "+id));
		
		order.setStatus(status);
		return orderRepository.save(order);
	}

	public void deleteOrder(Long orderid) {
		Order order=orderRepository.findById(orderid).orElseThrow(() -> new OrderNotFoundException("Order not found for id: "+orderid));

		orderRepository.delete(order);
	}
	
	
}
