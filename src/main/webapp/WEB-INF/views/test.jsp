<body>
	<%@include file="header.jsp"%>
	<!-- Layout wrapper -->
	<div class="layout-wrapper layout-content-navbar">
		<div class="layout-container">
<%-- 			<%@include file="aside.jsp"%> --%>
			<!-- / Menu -->

			<!-- Layout container -->
			<div class="layout-page">
				<!-- Navbar -->
<%-- 				<%@include file="navbar.jsp"%> --%>

				<!-- Content wrapper -->
				<div class="content-wrapper">
					<!-- Content -->
					<div class="container-xxll flex-grow-1 container-p-y rightprofile">
						<div class="row">
							<!-- Basic Layout -->
							<div class="col-xxl">
								<div class="card mb-4">
									<div
										class="card-header d-flex align-items-center justify-content-between mb-0">
										<h5 class="mb-0">Edit Lead</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="leadList"><i class="bx bx-arrow-back me-1"></i>
														Back </a></li>
											</ul>
										</div>
									</div>
									<div class="card-body mt-4">
										<form action="edit-Lead"
											onSubmit="return validateLeadDetails()" method="post">
											<div class="row">

												 <div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
													<label
															class="form-label" for="client">Client </label> 
															<input
															type="text" value="${LeadDetails.clientName}"
															class="form-control" id="budget" name="clientid"
															 disabled="disabled" />
													</div>
												</div> 

												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="status">Status </label> <select
															class="form-control form-select select2" id="status"
															name="leadtracker.status">

															<option disabled>Select</option>
															<c:forEach var="option" items="${leadstatusList}">
																<option value="${option.id}"
																	${option.id == LeadDetails.status ? 'selected' : ''}>${option.statusName}</option>
															</c:forEach>
														</select>

													</div>
												</div>
												
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="leadRemark">Lead
															Remark </label> <input type="text"
															value="${LeadDetails.leadRemark}" class="form-control"
															id="leadRemark" name="leadtracker.leadRemark"
															maxlength="50" placeholder="Enter lead Remark" />

													</div>
												</div>

												<hr>

												
											<!-- <div class="text-end"> -->
											<button type="submit" class="btn btn-primary">Update</button>

										</form>
									</div>
								</div>

							</div>
						
						from above form calling edit-Lead 
						
							@PostMapping("/edit-Lead")
	public String editLead(@ModelAttribute LeadDetailsRequest leadDetailsRequest, Model model,
			HttpServletRequest httpServletRequest)
			throws RestClientException, URISyntaxException, JsonProcessingException, ParseException {

		try {
			UserPrincipal u = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			//leadDetailsRequest.setUserId(u.getId());
		//	leadDetailsRequest.getId();
			leadDetailsRequest.getReminder().setSourceId(leadDetailsRequest.getId());
			log.info(""+leadDetailsRequest.getReminder().getSourceId());
			leadDetailsRequest.getLeadtracker().getLeadRemark();
			leadDetailsRequest.setLeadRemark(leadDetailsRequest.getLeadtracker().getLeadRemark());
			leadDetailsRequest.getLeadtracker().getStatus();
			leadDetailsRequest.setStatus(leadDetailsRequest.getLeadtracker().getStatus());
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
			if (leadDetailsRequest.getReminder().getRemainderDate() != null
					&& !leadDetailsRequest.getReminder().getRemainderDate().toString().equals("")) {

				Date strDate = formatter.parse(leadDetailsRequest.getReminder().getRemainderDate().toString());
				String newDate = formatter1.format(strDate);
				leadDetailsRequest.getReminder().setRemainderDate(newDate);
				
				leadDetailsRequest.setUserId(u.getId());
				leadDetailsRequest.getReminder().setUserId(u.getId());
				log.info(leadDetailsRequest.getReminder().getUserId());
				log.info(":::::::"+leadDetailsRequest);
			}
			WebClientResponse s = myWebClient
					.post(Configs.urls.get("updateLeadDetails").getUrl(), leadDetailsRequest).block();
			log.info(s.getStatusCode());
			log.info(s.getBody());
			ServiceResponseWrapperModel<List<LeadDetailsRequest>> editLeadResponseModel = objectMapper.readValue(
					s.getBody().toString(), new TypeReference<ServiceResponseWrapperModel<List<LeadDetailsRequest>>>() {
					});
			
			model.addAttribute("LeadDetails", editLeadResponseModel.getData());
			model.addAttribute("leadTrackHistory", editLeadResponseModel.getData());

		} catch (WebClientResponseException e) {
			log.info(e.getStatusCode());
			log.info(e.getMessage());
			log.info(e.getResponseBodyAsString());
		}
		return "redirect:/leadList";

	}
	@PostMapping(path = "/updateLeadDetails")
	public ResponseEntity<Object> udpateLeadDetails(@RequestBody com.comunus.salesCore.model.LeadDetailsRequest leadDetailsRequest) throws CustomException{
		log.info(new JSONObject(leadDetailsRequest));
		return ResponseEntity.ok(leadService.update(leadDetailsRequest));
	}

@Override
	public ServiceResponseWrapperModel<LeadDetailsRequest> update(LeadDetailsRequest leadDetailsRequest) throws CustomException {
		ServiceResponseWrapperModel<LeadDetailsRequest> response = new  ServiceResponseWrapperModel<>();
	
		log.info("in lead deatils update call" + leadDetailsRequest);
		SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(
				context.getBean(request.getHeader("domainName"), JdbcTemplate.class));
		SqlParameterSource in = new MapSqlParameterSource().addValue("Json_data", new JSONObject(leadDetailsRequest))
				.addValue("flag", "U");
		String schema_name=request.getHeader("domainName");
		Map<String, Object> out = simpleJdbcCall.withProcedureName(schema_name+"_SP_SALES_LEAD_DETAILS").execute(in);
		for (Entry<String, Object> map : out.entrySet()) {
			log.info(map.getKey() + ":" + map.getValue());
			
		}

		if ((Integer) out.get("sp_status") == 0) {
			response.setErrors(new APIErrorModel("0000", ""));

		} else {	
			log.info(out.get("sp_status"));
			log.info(out.get("message"));
			response.setErrors(new APIErrorModel("1111", "Please Try again later!!"));
			throw new CustomException("Please Try again later!!");
		}

		return response;
	}
	
						
				elseif flag='U' then
				
				    INSERT INTO `SALES_LEAD_TRACKER` (
            `LEAD_ID`, `LEAD_UPDATED_TS`, `REMARK`, `STATUS`,`FILE_NAME`, `FILE`
        ) VALUES (
            JSON_UNQUOTE(JSON_EXTRACT(`Json_data`, '$.id')),
            NOW(),
            JSON_UNQUOTE(JSON_EXTRACT(`Json_data`, '$.leadtracker.leadRemark')),
			JSON_UNQUOTE(JSON_EXTRACT(`Json_data`, '$.leadtracker.status')),
             JSON_UNQUOTE(JSON_EXTRACT(`Json_data`, '$.leadtracker.filename')),
              JSON_UNQUOTE(JSON_EXTRACT(`Json_data`, '$.leadtracker.file'))
        );
				
				table
				sales_lead_tracker
				
				Columns:
ID int AI PK 
LEAD_ID int 
LEAD_UPDATED_TS datetime 
REMARK varchar(200) 
STATUS int 
FILE_NAME varchar(45) 
FILE longblob 
CREATED_BY varchar(45) 
CREATED_DATE datetime 
UPDATED_BY varchar(45) 
UPDATED_DATE datetime

add file upload field in jsp save that file in Database using the above flow code standard 
				
				
				
				
				
				