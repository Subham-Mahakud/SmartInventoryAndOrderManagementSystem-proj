package com.product.inventory.response;

import java.util.List;

import lombok.Data;

@Data
public class ResponseMessage {

	private int statusCode;
	private String status;
	private String message;
	private Object data;
	private List<?> list;

	public ResponseMessage(int statusCode, String status, String message) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
	}

	public ResponseMessage(int statusCode, String status, String message, Object data) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public ResponseMessage(int statusCode, String status, String message, List<?> list) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.list = list;
	}

}
