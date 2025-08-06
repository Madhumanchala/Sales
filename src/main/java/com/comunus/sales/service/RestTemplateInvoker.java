package com.comunus.sales.service;

import java.net.URISyntaxException;

import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.comunus.sales.model.ServiceDetailsModel;

public interface RestTemplateInvoker {

	public <T> T getForObject(Object requestBody, ServiceDetailsModel reqDetails, Class<T> returnType)
			throws RestClientException, URISyntaxException;

	public <T> T getForObjectCustom(Object requestBody, ServiceDetailsModel reqDetails, Class<T> returnType,
			RestTemplate restTemplate) throws RestClientException, URISyntaxException;

}
