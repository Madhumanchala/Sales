package com.comunus.sales.model;

import java.util.HashMap;

import lombok.Data;

@Data
public class LoginRes {
	
	private HashMap<String, Object> data;
	private String errors;

}
