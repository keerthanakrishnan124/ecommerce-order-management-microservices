package com.ecommerce.order_service.exception;

public class OrderNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public OrderNotFoundException(String msg) {
		super(msg);
	}

	
}
