package com.comunus.sales.model;

import lombok.Data;

@Data
public class APIResponse<T> {
	
	private T data;
	private APIErrorModel error;

}
