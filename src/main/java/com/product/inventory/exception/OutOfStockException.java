package com.product.inventory.exception;

public class OutOfStockException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public OutOfStockException(String name) {
		super(name);
	}
	
	

}
