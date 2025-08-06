package com.comunus.sales.config;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;

import com.comunus.sales.model.UrlMaster;

import lombok.extern.log4j.Log4j2;

@Configuration
@Log4j2
public class Configs {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public static HashMap<String, UrlMaster> urls;
	
	@PostConstruct
	public void init() {
		refresh();
	}
	
	public void refresh() {
		SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(jdbcTemplate);
		SqlParameterSource in = new MapSqlParameterSource()
//				.addValue("API_NAME", "Login API")
				;
		Map<String, Object> out = simpleJdbcCall.withProcedureName("sp_get_all_api_urls").execute(in);
		log.info(out);
		
		if((Integer) out.get("sp_status")==0) {
			urls=new HashMap<>();
			List<Map<String,Object>> d =   (List<Map<String, Object>>) out.get("#result-set-1"); 
			for (Map<String, Object> map : d) {
				urls.put((String)map.get("NAME"), new UrlMaster((String)map.get("NAME"),(String) map.get("URL"),(String) map.get("TIME_OUT")));
			}
		}
	}
	
	
}
