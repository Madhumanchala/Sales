package com.comunus.sales.controller;

import java.net.URISyntaxException;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.Configs;
import com.comunus.sales.model.ClientManagerDetails;
import com.comunus.sales.model.ClientDetailsResponse;
import com.comunus.sales.model.DepartmentResponse;
import com.comunus.sales.model.GetLeads;
import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.UrlMaster;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Controller
public class ClientController {

	
	
	public static void main(String[] args) {
		int [] numbers= {1,2,3};
		
		int sum=0;
		
		for(int i=0;i<numbers.length;i++)
		{
			sum= sum+numbers[i];
		}
		System.out.println("Sum of all "+sum);
	}

}
