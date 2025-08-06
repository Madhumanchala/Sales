package com.comunus.sales.config;

import java.io.IOException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map.Entry;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.model.LoginRequest;
import com.comunus.sales.model.LoginRes;
import com.comunus.sales.model.UserDto;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import lombok.var;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;

@Log4j2
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    public CustomAuthenticationProvider() {
        super();
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        final var username = authentication.getName();
        final var password = authentication.getCredentials().toString();

        // Make a request to the API to authenticate the user and obtain the JWT token
//        final var apiUrl = authBaseurl + authLoginEndpoint;

        // Prepare the request body
        final MultiValueMap<String, String> requestBody = new LinkedMultiValueMap<>();
        requestBody.add("username", username);
        requestBody.add("password", password);
        
    	LoginRequest loginRequest = new LoginRequest();
		loginRequest.setUsername(username);
		loginRequest.setPassword(password);
        
        
    	UserDto userDetails = new UserDto();

//		log.info(httpServletRequest.getHeader("host"));
		WebClient webClient = WebClient.create();
		
		 HttpHeaders headers = new HttpHeaders();
//	        headers.add("Content-Type", "application/json");
//	    	headers.add("domainName",httpServletRequest.getHeader("host").split(":")[0]);
	    	headers.add("domainName","localhost");
	    	BodyInserters.fromValue(loginRequest);
	    	LoginRes response;
			try {
				ResponseEntity<LoginRes> s  = null;
				
				
				 s  = webClient.post()
//				.uri(urlDetails.getUrl())
				.uri("http://localhost:8082/sales/login")
				.headers(h -> h.addAll(headers))
				.bodyValue(loginRequest)
				.retrieve()
				.toEntity(LoginRes.class)
				.block();
				response=s.getBody();
				HttpHeaders h = s.getHeaders();
				
				for (Entry<String, List<String>> i : h.entrySet()) {
					log.info(i.getKey()+":"+i.getValue());
					
				}
				log.info(s.getStatusCode());
				log.info(s.getStatusCodeValue());
//				httpServletRequest.getSession().setAttribute("token", response.getData().get("token"));
				
				
//				log.info(response);
			} catch (WebClientResponseException  e) {
				// TODO Auto-generated catch block
				log.info(e.getStatusCode());
				log.info(e.getMessage());
				log.info(e.getResponseBodyAsString());
				throw new BadCredentialsException("Invalid username or password");
			}
        

        // Send the request to the API
//        final var restTemplate = new RestTemplate();
//        final var responseEntity = restTemplate.postForEntity(apiUrl, requestBody, TokenModel.class);

//        if (responseEntity.getStatusCode() != HttpStatus.CREATED) {
//            throw new BadCredentialsException("Invalid username or password");
//        }

        log.info("Login Success");

        // Extract the JWT token from the response body and extract the role from the
        // JWT token
//        final var responseBody = responseEntity.getBody();
//        if (responseBody == null) {
//            throw new BadCredentialsException("Access token not valid");
//        }

//        final var claims = parseClaims(responseBody.getAccessToken());
//        final var role = extractRoleFromJwtToken(claims);

        // Create an authenticated token with the username, password, and authorities
        List<GrantedAuthority> authorities = new ArrayList<>();
//        authorities.add(new SimpleGrantedAuthority(role));
        authorities.add(new SimpleGrantedAuthority("SDE"));
        Authentication authenticatedToken = new UsernamePasswordAuthenticationToken(username, password,
                authorities);

        // Store the access and refresh token in the session
        SecurityContextHolder.getContext().setAuthentication(authenticatedToken);
        ServletRequestAttributes request = (ServletRequestAttributes) RequestContextHolder
                .currentRequestAttributes();
        HttpSession session = request.getRequest().getSession(false);
//        session.setAttribute("accessToken", responseBody.getAccessToken());
//        session.setAttribute("refreshToken", responseBody.getRefreshToken());

        // Set session expiration based on JWT expiration time
//        final var jwtExpiration = claims.getExpiration();
//        final var sessionTimeoutInMillis = jwtExpiration.getTime() - System.currentTimeMillis();
//        final var sessionExpiration = sessionTimeoutInMillis / 1000;
//        session.setMaxInactiveInterval((int) sessionExpiration);

        return authenticatedToken;}

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }

//    private PublicKey signingKey() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
//        final byte[] signingKey = this.getClass().getClassLoader().getResourceAsStream("jwt.pub")
//                .readAllBytes();
//        String publicKeyPem = new String(signingKey)
//                .replace("-----BEGIN PUBLIC KEY-----", "")
//                .replaceAll("\\n", "")
//                .replace("-----END PUBLIC KEY-----", "");
//        byte[] keyContentAsBytes = Base64.getDecoder().decode(publicKeyPem);
//        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyContentAsBytes);
//        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//        return keyFactory.generatePublic(keySpec);
//    }

//    private Claims parseClaims(String jwtToken) {
//        try {
//            return Jwts.parserBuilder().setSigningKey(signingKey()).build().parseClaimsJws(jwtToken).getBody();
//        } catch (SignatureException | ExpiredJwtException | UnsupportedJwtException | MalformedJwtException
//                | IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException | IOException e) {
//            log.error("Parse Claims Error", e);
//            throw new BadCredentialsException("Access token not valid");
//        }
//    }

    private String extractRoleFromJwtToken(Claims claims) {
        String role = claims.get("role", String.class);
        return "ROLE_" + role;
    }

}
