package com.comunus.sales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@SpringBootApplication 
//@PropertySources({@PropertySource(value= "file:/C:/Users/comunus186/Music/sales.properties/sales.properties",ignoreResourceNotFound = true)})
//@PropertySources({@PropertySource(value = "file:${catalina.base}/sales.properties", ignoreResourceNotFound = true)})
public class SalesWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesWebApplication.class, args);
	}

}

