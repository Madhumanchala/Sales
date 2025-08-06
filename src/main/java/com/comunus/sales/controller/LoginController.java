package com.comunus.sales.controller;

//import java.lang.System.Logger;
import java.net.URISyntaxException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.comunus.sales.config.AuthProvider;
import com.comunus.sales.config.Configs;
import com.comunus.sales.config.WebClientConfig;
import com.comunus.sales.config.WebClientResponse;
import com.comunus.sales.model.ChangePasswordRequest;
import com.comunus.sales.model.ContactForm;
import com.comunus.sales.model.LeadStatusResponse;
import com.comunus.sales.model.ServiceResponseWrapperModel;
import com.comunus.sales.model.UserPrincipal;
import com.comunus.sales.utility.AESUtility;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Controller
@Log4j2
public class LoginController {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuthProvider authProvider;

	@Autowired
	WebClientConfig myWebClient;

	@Autowired
	@Qualifier("objectMapper2")
	private ObjectMapper objectMapper;

//	@GetMapping("/getImage")
//	public ResponseEntity<byte[]> getImage(@RequestParam("logoId") String logoId, HttpServletRequest request) {
//		try {
//			String rootPath = System.getProperty("catalina.base");
//			String filePath = rootPath + File.separator + logoId + ".png";
//
//			// Log the file path
//			System.out.println("File Path: " + filePath);
//
//			// Read file as byte array
//			Path path = Paths.get(filePath);
//			byte[] data = Files.readAllBytes(path);
//
//			// Return the image
//			HttpHeaders headers = new HttpHeaders();
//			headers.setContentType(MediaType.IMAGE_PNG);
//			return new ResponseEntity<>(data, headers, HttpStatus.OK);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			// Handle error, for now return a 404
//			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//		}
//	}

	@GetMapping({ "/", "/login" })
	public String index(ModelMap modelMap, Model model, HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException {

		try {
			String logoId = "";
			modelMap.addAttribute("errorMessage", httpServletRequest.getSession().getAttribute("errorMessage"));
			httpServletRequest.getSession().removeAttribute("errorMessage");

			StringBuffer userHost = httpServletRequest.getRequestURL();
			String url = userHost.toString();
			//String url1 = "http://localhost:8081/kamal";

			log.info("URL Is ================= " + url);
			
			if (url.startsWith("http://mysalestracker.in/sales/") || url.startsWith("https://mysalestracker.in/")) {
				
				log.info("Inside if Condition!!!!!!!!!!!!!!!!!!!!");
				return "index";
			} 
			else
			{
				log.info("Inside else condition !!!!!!!!!!!!!!!");
			WebClientResponse companyListResponse = myWebClient
					.post(Configs.urls.get("getCompanydetails").getUrl(), new ContactForm()).block();
			log.info(companyListResponse.getStatusCode());
			log.info(companyListResponse.getBody());

			String responseBody = companyListResponse.getBody().toString();
			log.info("Response Body: " + responseBody);

			ObjectMapper objectMapper = new ObjectMapper();
			ServiceResponseWrapperModel<List<ContactForm>> saveUserResponseWrapperModel = objectMapper
					.readValue(responseBody, new TypeReference<ServiceResponseWrapperModel<List<ContactForm>>>() {
					});
			List<ContactForm> companyList = saveUserResponseWrapperModel.getData();
			
				log.info("Inside else Condition!!!!!!!!!!!!!!!!!!!!");
				for (int i = 0; i < companyList.size(); i++) {
					log.info("size : " + companyList.size());
					log.info("condition : " + url.equalsIgnoreCase(companyList.get(i).getCompanyDomain()));
					if (companyList.get(i).getCompanyDomain() != null) {
						if (url.contains(companyList.get(i).getCompanyDomain())) {
							log.info("domain name : " + companyList.get(i).getCompanyDomain());
							logoId = String.valueOf(companyList.get(i).getId());
							log.info("COMAPNY ID ::  " + logoId);
							model.addAttribute("logoId", logoId);
							return "login";
						}
					} else {
						log.info("COMPANY_DOMAIN IS NUll ");
					}
				}
				log.info("Inside else Condition!!!!!!!!!!!!!!!!!!!!");
				return "login";
			}
			
		} catch (Exception e) {
			log.error("An unexpected error occurred: " + e.getMessage(), e);
			log.info("An unexpected error occurred Returned login page : " + e.getMessage(), e);
			return "error";
		}
		

	}

	@GetMapping("/logout")
	public String logount(HttpServletRequest request, HttpServletResponse response) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null) {
			new SecurityContextLogoutHandler().logout(request, response, auth);
		}
		return "/";
	}

	@GetMapping("/changepassword")
	public String changepassword(Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside changepassword Method :::::::::::::");

		return "change-password";
	}
	
	@GetMapping("/companyRegistration")
	public String companyRegistration(Model model, LeadStatusResponse leadStatusResponse,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException {

		log.info("Inside companyRegistration Method :::::::::::::");

		return "index";
	}

	@PostMapping("/setPassword")
	@ResponseBody
	public String setPassword(@RequestBody ChangePasswordRequest changePasswordRequest,
			HttpServletRequest httpServletRequest) throws Exception {

		try {
			String current = changePasswordRequest.getCurrentPassword();
			String abc = AESUtility.encrypt(current);
			changePasswordRequest.setCurrentPassword(abc);
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			changePasswordRequest.setEmailId(u.getEmailId());
			log.info(":::" + changePasswordRequest);
			WebClientResponse response = myWebClient
					.post(Configs.urls.get("changepassword").getUrl(), changePasswordRequest).block();
			log.info(response.getStatusCode());
			log.info("::::::=======" + response.getBody());
			return response.getBody();
		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return null;

	}

}
