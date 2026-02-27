package com.coep.employee.common;

import org.springframework.http.HttpStatus;

public class ApiResponse<T> {
	
	private String message;
	private HttpStatus Ok;
	private T data;
	
	public ApiResponse(String message, HttpStatus ok, T data) {
		super();
		this.message = message;
		Ok = ok;
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public HttpStatus getOk() {
		return Ok;
	}

	public void setOk(HttpStatus ok) {
		Ok = ok;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
	
	
	
	

}
