package com.comunus.sales.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.comunus.sales.model.UserPrincipal;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.log4j.Log4j2;

@Component
@Log4j2
public class JwtTokenUtil implements Serializable {

	private static final long serialVersionUID = -2550185165626007488L;
	
	public static final long JWT_TOKEN_VALIDITY = 5*60*60;

//	@Value("${jwt.secret}")
	private String secret="fF7PvoUzL4l7qnIf8bZCwKgNBaYo47mMfF7PvoUzL4l7qnIf8bZCwKgNBaYo47mMfF7PvoUzL4l7qnIf8bZCwKgNBaYo47mMfF7PvoUzL4l7qnIf8bZCwKgNBaYo47mM";

	public String getUsernameFromToken(String token) {
		return getClaimFromToken(token, Claims::getSubject);
	}

	public Date getIssuedAtDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getIssuedAt);
	}

	public Date getExpirationDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getExpiration);
	}

	public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = getAllClaimsFromToken(token);
		return claimsResolver.apply(claims);
	}

	private Claims getAllClaimsFromToken(String token) {
		return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
	}

	private Boolean isTokenExpired(String token) {
		final Date expiration = getExpirationDateFromToken(token);
		return expiration.before(new Date());
	}

	private Boolean ignoreTokenExpiration(String token) {
		// here you specify tokens, for that the expiration is ignored
		return false;
	}

	public String generateToken(Authentication authentication) throws JsonProcessingException {
//		log.info(authentication);
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
		userPrincipal.setAuthorities(null);
		Map<String, Object> claims = new HashMap<>();
		ObjectMapper mapper = new ObjectMapper();
		
		return doGenerateToken(claims, mapper.writeValueAsString(userPrincipal));
	}

	private String doGenerateToken(Map<String, Object> claims, String subject) {

		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY*1000)).signWith(SignatureAlgorithm.HS512, secret).compact();
//		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis())).setExpiration(new Date(System.currentTimeMillis() + 600000L)).signWith(SignatureAlgorithm.HS256, "default").compact();
	}

	public Boolean canTokenBeRefreshed(String token) {
		return (!isTokenExpired(token) || ignoreTokenExpiration(token));
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		final String username = getUsernameFromToken(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
	
	public UserPrincipal getJWT(String token) throws JsonMappingException, JsonProcessingException {
		Claims claims = Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
		ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);;
		log.info(claims.getSubject());
		JSONObject obj = new JSONObject(claims.getSubject());
//		JSONArray roles = (JSONArray) obj.get("authorities");
		ArrayList<String> l = new ArrayList<>();
		
		
//		for (Object o : roles) {
//			 JSONObject jsonO = (JSONObject) o;
//			 	l.add(jsonO.getString("authority"));
//		}
//		
//		log.info(roles);
		obj.remove("authorities");
		List<GrantedAuthority> authorities = l.stream().map(role ->
		new SimpleGrantedAuthority("ROLE_"+role)).collect(Collectors.toList());
		UserPrincipal customPayload = mapper.readValue(obj.toString(), UserPrincipal.class);
//		customPayload.setAuthorities(authorities);
		return customPayload;
	}
}
