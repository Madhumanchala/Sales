<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<html lang="en" class="light-style  ">

<head>
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1,maximum-scale=1,user-scalable=0">
<title>Sales Management</title>
<meta name="description" content="" />
<link rel="icon" type="image/x-icon" href="img/favicon.ico" />
<!-- Icons.  icon fonts -->
<link rel="stylesheet" href="fonts/boxicons.css" />
<!-- Core CSS -->
<link rel="stylesheet" href="css/datatables.bootstrap5.css" />

<link rel="stylesheet" href="css/bootstrap-datetimepicker.min.css" />
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
<link rel="stylesheet" href="css/select2.css" />
<link rel="stylesheet" href="css/style.css" />


</head>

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
										<h5 class="mb-0">Edit Client</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="#" onclick="submitClientListForm()" ><i class="bx bx-arrow-back me-1"></i>
														Back </a></li>
											</ul>
										</div>
									</div>
									<div class="card-body mt-4">
										<form action="update-Client" 
											 method="post">
											<div class="row">
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
													 <span class="addClient" data-bs-toggle="modal"
															data-bs-target="#addClientManagermodal"> <a
															href="#"> <i class="bx bx-plus"></i> Add Client Manager
														</a>
														</span> 
													<input type="hidden" id="id" name="id"
															value="${clientDetails.id}">
														<label class="form-label" for="clientName">Client
															Name </label> <input type="text" 
															value="${clientDetails.clientName}" class="form-control"
															id="clientName" name="clientName"
															placeholder="Enter Client Name" />
															<span id="clientName-span"></span>
															<div id="suggestion"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="clientNation">Client
															Nation </label> <input type="text" 
															value="${clientDetails.clientNation}"class="form-control"
															id="clientNation" name="clientNation"
															placeholder="Enter Client Nation" />
															<span id="clientNation-span"></span>
															<div id="suggestion1"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="Client Location">Client
															Location </label> <input type="text" 
															value="${clientDetails.clientLocation}"class="form-control"
															id="clientLocation" name="clientLocation"
															placeholder="Enter Client Location" />
															<span id="clientLocation-span"></span>
															<div id="suggestion2"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="clientAddress">Client
															Address </label> <input type="text"
															value="${clientDetails.clientAddress}"
															class="form-control" id="clientAddress"
															name="clientAddress" placeholder="Enter Client Address" />
															<span id="clientAddress-span"></span>
															<div id="suggestion4"></div>
													</div>
												</div>
												<div class="modal-footer">
													<button type="submit" class="btn btn-primary ">Update
														Client</button>
												</div>


												<hr>

												<!-- Manager Details Table -->
                                                <div class="col-lg-12 col-md-12 col-sm-12 mt-4">
													<h4>Client Managers</h4>
													<div class="table-responsive">
														<div id="no-more-tables">
															<table id="clientList" class="table tablelist leadList"
																style="width: 100%;">
																<thead>
																	<tr>
																		<th>Manager Name</th>
																		<th>Mobile No</th>
																		<th>Email</th>
																		<th>Designation</th>
																		<th>Action</th>
																	</tr>
																</thead>
																<tbody>
																	<c:forEach items="${managerDetails}" var="manager">
																		<tr>
																			<td data-title="Client Name">${manager.managername}</td>
																			<td data-title="Client Name">${manager.mobileno}</td>
																			<td data-title="Client Name">${manager.emailId}</td>
																			<td data-title="Client Name">${manager.designation}</td>
																			<td data-title="Action">
																<span class="edit" data-bs-toggle="modal" data-bs-target="#editClientManagerModal" data-id="${manager.id}">
																	<a href="#" data-bs-toggle="tooltip" data-bs-placement="top" title="Edit"> <i class="bx bx-edit-alt me-1"></i> </a>
																</span>
															</td>
																		</tr>
																	</c:forEach>
																</tbody>
															</table>
														</div>
													</div>
												</div>
                                        </form>
									</div>
								</div>

							</div>
							<!-- Basic with Icons -->
						</div>
					</div>
					<!-- / Content -->

					<!-- Footer -->
						<%@include file="footer.jsp"%>
					<!-- / Footer -->
					<div class="content-backdrop fade"></div>
				</div>
				<!-- Content wrapper -->
			</div>
			<!-- / Layout page -->
		</div>
		<!-- Overlay -->
		<div class="layout-overlay layout-menu-toggle"></div>
	</div>
	<!-- / Layout wrapper -->

<!-- Modal addClientManagermodal -->
	<div class="modal fade" id="addClientManagermodal"
		data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
		aria-labelledby="addClientManagermodalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<form id="clientManagerDetailsForm">
					<div class="modal-header">
						<h1 class="modal-title fs-3" id="addClientManagermodalLabel">Create
							Client Manager</h1>
						<button type="button" id="closeAddClientManagermodal"
							class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
					</div>
					<div class="modal-body">
						<div class="row">

							
							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
								<input type="hidden" id="clientid" name="clientid"
															value="${clientDetails.id}">
									<label class="form-label" for="name">Client</label> <input
										type="text" class="form-control" id="managername"
										name="clientid" 
											value="${clientDetails.clientName}"placeholder="Enter Name"  disabled="disabled"/>
											<div id="suggestion"></div>
								</div>
							</div>
							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
									<label class="form-label" for="department">Department
										ID</label> <select class="form-control form-select select2"
										id="departmentid" name="departmentid">
										<option disabled selected>Select</option>
										<c:forEach items="${ departmentList}" var="d">
											<option value='${d.id}'>${d.departmentName}</option>
										</c:forEach>
									</select>

								</div>
							</div>
							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
									<label class="form-label" for="name">Manager Name </label> <input
										type="text" class="form-control" id="managernames"
										name="managername" placeholder="Enter Name" />
										<div id="suggestion101"></div>
								</div>
							</div>

							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
									<label class="form-label" for="mobile">Mobile No</label> <input
										type="text" class="form-control" id="mobileno" name="mobileno" maxlength="10"
										placeholder="Enter Mobile" />
										<div id="suggestion102"></div>
								</div>
							</div>
							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
									<label class="form-label" for="emailId">Email id </label> <input
										type="text" class="form-control" id="emailId" name="emailId"
										placeholder="Enter Email id" />
										<div id="suggestion103"></div>
								</div>
							</div>
							<div class="col-lg-12 col-md-12 col-sm-12">
								<div class="form-group">
									<label class="form-label" for="designation">Designation
									</label> <input type="text" class="form-control" id="designation"
										name="designation" placeholder="Enter Designation" />
										<div id="suggestion104"></div>
								</div>
							</div>
							
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-primary "
							onclick="saveClienManagertDetails()">Submit</button>
					</div>
				</form>
			</div>
		</div>
	</div>
	
	<!-- Modal editClientManager -->
<div class="modal fade" id="editClientManagerModal"
     data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
     aria-labelledby="editClientManagerModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form id="editClientManagerDetailsForm">
                <div class="modal-header">
                    <h1 class="modal-title fs-3" id="editClientManagerModalLabel">Edit Client Manager</h1>
                    <button type="button" id="closeEditClientManagerModal"
                            class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="row">
                        <input type="hidden" id="editManagerId" name="id" >
                         <input type="hidden" id="editManagerclientid" name="clientid" >
                        <div class="col-lg-12 col-md-12 col-sm-12">
                            <div class="form-group">
                                <label class="form-label" for="editManagerName">Manager Name</label>
                                <input type="text" class="form-control" id="editManagerName" name="managername"
                                       placeholder="Enter Name"/>
                                       <span id="editmanagerName-span"
										class="error-message"></span>
									<div id="suggestion15"></div>
                            </div>
                        </div>
                         <div class="col-lg-12 col-md-12 col-sm-12">
                            <div class="form-group">
                                <label class="form-label" for="editDepartmentId">Department</label>
                                <select class="form-control form-select select2" id="editDepartmentId" name="departmentid">
                                    <option disabled selected>Select</option>
                                    <c:forEach items="${ departmentList}" var="d">
                                        <option value='${d.id}'>${d.departmentName}</option>
                                    </c:forEach>
                                </select>
                                <span id="editDepartmentId-span" class="error-message"></span>
                            </div>
                        </div>
                        <div class="col-lg-12 col-md-12 col-sm-12">
                            <div class="form-group">
                                <label class="form-label" for="editMobileNo">Mobile No</label>
                                <input type="text" class="form-control" id="editMobileNo" name="mobileno" maxlength="10"
                                       placeholder="Enter Mobile"/>
                                       <span id="editMobileNo-span" class="error-message"></span>
                            </div>
                        </div>
                        <div class="col-lg-12 col-md-12 col-sm-12">
                            <div class="form-group">
                                <label class="form-label" for="editEmailId">Email id</label>
                                <input type="text" class="form-control" id="editEmailId" name="emailId"
                                       placeholder="Enter Email id"/>
                                       <span
										id="editEmailId-span" class="error-message"></span>
										<div id="suggestion66"></div>
                            </div>
                        </div>
                        <div class="col-lg-12 col-md-12 col-sm-12">
                            <div class="form-group">
                                <label class="form-label" for="editDesignation">Designation</label>
                                <input type="text" class="form-control" id="editDesignation" name="designation"
                                       placeholder="Enter Designation"/>
                                       
<span
										id="editDesignation-span" class="error-message"></span>
									<div id="suggestion88"></div>
                            </div>
                        </div>
                       
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-primary" onclick="updateClientManagerDetails()">Update</button>
                </div>
            </form>
        </div>
    </div>
</div>
	
	
<!-- Notification Modal -->
<div class="modal fade" id="notificationModal" tabindex="-6" aria-labelledby="notificationModalLabel" aria-hidden="true">
    <div class="modal-dialog" style="max-width:320px;">
        <div class="modal-content text-center">
            <div class="modal-header justify-content-center">
                <h5 class="modal-title" id="notificationModalLabel">Notification</h5>
              
            </div>
            <div class="modal-body">
                <p id="notificationMessage"></p>
            </div>
            <div class="modal-footer justify-content-center">
                <button type="button" class="btn btn-primary" onClick="window.location.reload();">OK</button>
            </div>
        </div>
    </div>
</div>
	
	<!-- Core JS 
	<script src="js/jquery.js"></script>
	<script src="js/popper.js"></script>
	<script src="js/bootstrap.js"></script>
	<script src="js/helpers.js"></script>
	<script src="js/perfect-scrollbar.js"></script>
		<script src="js/dataTables.js"></script>
	<script src="js/dataTables.bootstrap5.js"></script>
	<script src="js/menu.js"></script>
	<script src="js/select2.js"></script>
	<script src="js/moment.min.js"></script>
	<script src="js/bootstrap-datetimepicker.min.js"></script> -->

	<script src="js/main.js"></script>

	<script type="text/javascript">
	
	function submitClientListForm() {
	    // Create a form dynamically to submit the POST request
	    var form = document.createElement('form');
	    form.method = 'POST';
	    form.action = 'clientList';  // The URL where the POST request should go

	    document.body.appendChild(form); // Add the form to the document body
	    form.submit();  // Submit the form to trigger the POST request
	}
	
	
		 $(document).ready(function () {
				$('#clientList').dataTable();
			});
		 
		 $(document).ready(function() {
				$("#departmentid").select2({
					dropdownParent : $("#addClientManagermodal")
				});
				$("#clientManagerClient").select2({
					dropdownParent : $("#addClientManagermodal")
				});
			});
		 
		 
			function saveClienManagertDetails() {

				var formData = $("#clientManagerDetailsForm").serializeArray();

				if (!validateClientManagerDetailsForm()) {
					return;
				}

				var loginFormObjectt = {};
				$.each(formData, function(i, v) {
					loginFormObjectt[v.name] = v.value;
				});

				console.log(loginFormObjectt);
				$.ajax({
					url : "save-ClientManger",
					type : "POST",
					dataType : "json",
					contentType : "application/json; charset=utf-8",
					data : JSON.stringify(loginFormObjectt),
					success : function(result) {
						// when call is sucessfull
						
						 $('#addClientManagermodal').modal('hide');

			            showNotificationModal('Client Manager Details Saved Successfully ');

			            
				//		alert("Client Manager Saved!") 	
					//	$("#closeAddClientManagermodal").click();
						/* $("#client").select2().val($("#clientManagerClient").val())
								.trigger("change");
						$("form#clientManagerDetailsForm").trigger("reset");
						$("#clientManagerDetailsForm select").trigger("change"); */
		 	           // location.reload(); 
						
					},
					error : function(err) {
						// check the err for error details
					}
				});
			}
		 
			
			/*  function validateClientManagerDetailsForm() {
				//var clientManagerClient = $("#clientManagerClient").val();
				var managername = $("#managername").val();
				var mobileno = $("#mobileno").val();
				var emailId = $("#emailId").val();
				var designation = $("#designation").val();
				var departmentid = $("#departmentid").val();

			
				if (managername == null || managername == "") {
					alert("Invalid Manager Name")
					return false;
				} else if (managername.length > 50) {
					alert("Max length for Manager Name is 50");
					return false;
				} else if (mobileno == null || mobileno == "") {
					alert("Invalid Mobile No")
					return false;
				} else if (mobileno.length > 10) {
					alert("Max length for MobileNo is 10");
					return false;
				} else if (emailId == null || emailId == "") {
					alert("Invalid EmailId")
					return false;
				} else if (emailId.length > 50) {
					alert("Max length for EmailId is 50");
					return false;

				} else if (designation == null || designation == "") {
					alert("Invalid Designation")
					return false;
				} else if (designation.length > 50) {
					alert("Max length for Designation is 50");
					return false;
				} else if (departmentid == null || departmentid == "") {
					alert("Invalid Department")
					return false;
				}
				return true;
			} */
			
			
			  function validateClientManagerDetailsForm() {
		        clearErrors(); // Ensure previous error messages are cleared

		        var managername = $("#managernames").val();
		        var mobileno = $("#mobileno").val();
		        var emailId = $("#emailId").val();
		        var designation = $("#designation").val();
		        var departmentid = $("#departmentid").val();

		        var isValid = true;

		        if (managername === "") {
		            showError("#managernames", "Please Enter Manager Name.");
		            isValid = false;
		        }

		        if (mobileno === "" || mobileno.length !== 10) {
		            showError("#mobileno", "Please Enter valid Mobile No.");
		            isValid = false;
		        }

		        if (emailId === "" || emailId.length > 50) {
		            showError("#emailId", "Please Enter valid Email ID.");
		            isValid = false;
		        }

		        if (designation === "") {
		            showError("#designation", "Please Enter Designation.");
		            isValid = false;
		        }

		        if (!departmentid) {
		            showError("#departmentid", "Please select a Department.");
		            isValid = false;
		        }

		        // Prevent form submission if validation fails
		        if (!isValid) {
		            event.preventDefault();
		        }

		        return isValid;
		    }

		    function showError(inputId, message) {
		        // Check if there's already an error for the field, then add the error message
		        if ($(inputId).next(".text-danger").length === 0) {
		            $(inputId).after('<div class="text-danger">' + message + '</div>');
		        }
		    }

		    function clearErrors() {
		        // Clear any previously added error messages
		        $(".text-danger").remove();
		    }

		    // Event listeners to remove error message when user starts typing
		    $("#managernames").on('input', function() {
		        clearFieldError("#managernames");
		    });

		    $("#mobileno").on('input', function() {
		        clearFieldError("#mobileno");
		    });

		    $("#emailId").on('input', function() {
		        clearFieldError("#emailId");
		    });

		    $("#designation").on('input', function() {
		        clearFieldError("#designation");
		    });

		    $("#departmentid").on('change', function() {
		        clearFieldError("#departmentid");
		    });

		    // Helper function to clear error message for a specific field
		    function clearFieldError(inputId) {
		        $(inputId).next(".text-danger").remove();
		    }
		    
		    
		    
		    $("#managernames").on("input", function () {
		        var name = $(this).val();
		        var maxLength = 30;

		        // Allow only alphabets and single spaces
		        var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
		                              .replace(/\s+/g, ' ')       // Replace multiple spaces with a single space
		                              .trim();                    // Remove leading & trailing spaces

		        if (name !== cleanedName) {
		            $(this).val(cleanedName);
		            $("#suggestion101").text("Only alphabets allowed.").css("color", "red");
		            clearSuggestion("suggestion101");
		        } else if (cleanedName.length > maxLength) {
		            $(this).val(cleanedName.substring(0, maxLength));
		            $("#suggestion101").text("Max 30 characters allowed.").css("color", "red");
		            clearSuggestion("suggestion101");
		        } else {
		            $("#suggestion101").text("");
		        }
		    });
		    
		    
		    $("#mobileno").on(
					"input",
					function() {
						var mobileNo = $(this).val();

						if (!/^\d*$/.test(mobileNo)) {
							$(this).val(mobileNo.replace(/[^\d]/g, ''));
						}

						if (mobileNo.length > 0 && !/^[6789]/.test(mobileNo)) {
							$("#suggestion102").text(
									"Mobile number must start with 6, 7, 8, or 9")
									.css("color", "red");

							setTimeout(function() {
								$("#suggestion102").text("");
							}, 3000);
						} else {
							$("#suggestion102").text("");
						}
					});
		    
		    
		    $("#emailId")
			.on(
					"input",
					function() {
						var email = $(this).val().trim();
						var emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
						var minLength = 6;
						var maxLength = 255;

						var suggestion = $("#suggestion103");
						var emailField = $(this);
						var errorIcon = $("#emailId-spans");

						// Reset styles before validation
						emailField.css("border-color", "").removeClass(
								"invalid-email");
						errorIcon.hide();
						suggestion.text("");

						// Check length constraints first
						if (email.length < minLength) {
							emailField.addClass("invalid-email").css(
									"border-color", "red");
							errorIcon.show();
							suggestion.text("").css("color", "red");
							return;
						} else if (email.length > maxLength) {
							emailField.addClass("invalid-email").css(
									"border-color", "red");
							errorIcon.show();
							suggestion.text(
									"Email cannot exceed 255 characters.")
									.css("color", "red");
							emailField.val(email.substring(0, maxLength));
							return;
						}

						// Check email format
						if (!emailPattern.test(email)) {
							emailField.addClass("invalid-email").css(
									"border-color", "red");
							errorIcon.show();
							suggestion
									.text(
											"Please enter a valid email in the format: name@domain.com")
									.css("color", "red");
							return;
						}

						// If valid, reset error messages
						emailField.removeClass("invalid-email").css(
								"border-color", "");
						errorIcon.hide();
						suggestion.text("");
					});
		    
		    
		    
		    $("#designation").on("input", function () {
		        var name = $(this).val();
		        var maxLength = 30;

		        // Allow only alphabets and single spaces
		        var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
		                              .replace(/\s+/g, ' ')       // Replace multiple spaces with a single space
		                              .trim();                    // Remove leading & trailing spaces

		        if (name !== cleanedName) {
		            $(this).val(cleanedName);
		            $("#suggestion104").text("Only alphabets allowed.").css("color", "red");
		            clearSuggestion("suggestion104");
		        } else if (cleanedName.length > maxLength) {
		            $(this).val(cleanedName.substring(0, maxLength));
		            $("#suggestion104").text("Max 30 characters allowed.").css("color", "red");
		            clearSuggestion("suggestion104");
		        } else {
		            $("#suggestion104").text("");
		        }
		    });
		    
		    $("#manager")
				.on(
						"input",
						function() {
							var name = $(this).val();
							var namePattern = /^[a-zA-Z\s]*$/;
							var maxLength = 30;

							var cleanedName = name.replace(/[^a-zA-Z\s]/g, '');

							if (name !== cleanedName) {
								$(this).val(cleanedName);
								$("#suggestion10")
										.text(
												"Only alphabets (A-Z, a-z) and spaces are allowed.")
										.css("color", "red");
							} else if (cleanedName.length > maxLength) {
								$(this)
										.val(
												cleanedName.substring(0,
														maxLength));
								$("#suggestion10").text(
										"Max 30 characters allowed.").css(
										"color", "red");
							} else {
								$("#suggestion10").text("");
							}

							setTimeout(function() {
								$("#suggestion10").text("");
							}, 5000);
						});

		function validateEmail(email) {

			email = email.trim();

			var emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

			if (!emailPattern.test(email)) {

				document.getElementById("span-email").innerHTML = "Please enter a valid email ID in the format: name@domain.com.";
				document.getElementById("span-email").style.color = "red";

				setTimeout(function() {
					document.getElementById("span-email").innerHTML = "";
				}, 3000);

				return false;
			}

			document.getElementById("span-email").innerHTML = "";
			return true;
		}

		function validateForm() {

			var emailInput = document.getElementById('emailId').value;

			if (!validateEmail(emailInput)) {

				document.getElementById('emailId').focus();
				return false;
			}

			return true;
		}

		$("#designation")
				.on(
						"input",
						function() {
							var name = $(this).val();
							var namePattern = /^[a-zA-Z\s]*$/;
							var maxLength = 45;

							var cleanedName = name.replace(/[^a-zA-Z\s]/g, '');

							if (name !== cleanedName) {
								$(this).val(cleanedName);
								$("#suggestion13")
										.text(
												"Only alphabets (A-Z, a-z) and spaces are allowed.")
										.css("color", "red");
							} else if (cleanedName.length > maxLength) {
								$(this)
										.val(
												cleanedName.substring(0,
														maxLength));
								$("#suggestion13").text(
										"Max 45 characters allowed.").css(
										"color", "red");
							} else {
								$("#suggestion13").text("");
							}

							setTimeout(function() {
								$("#suggestion13").text("");
							}, 5000);
						});
			
			
			
			$(document).on('click', '.edit', function () {
			    var managerId = $(this).data('id');
			    fetchManagerDetails(managerId);
			});

			$("#editDepartmentId").select2({
			    dropdownParent: $("#editClientManagerModal")
			});

			// Function to fetch manager details and populate the modal
			function fetchManagerDetails(managerId) {
			    $.ajax({
			        url: "get-ClientManger", // Update to your correct endpoint
			        type: "POST",
			        dataType: "json",
			        contentType: "application/json",
			        data: JSON.stringify({ "id": managerId }),
			        success: function (data) {
			            console.log('AJAX CALL SUCCESS');
			            if (data.errors.errorCode == "0000") {
			                console.log('AJAX CALL SUCCESS', data);  // Add this line
			                var client = data.data;
			                console.log(client);  // Add this line
							// $("#editManagerclientid").val(client.clientid);
				            $('#editClientManagerModal #editManagerclientid').val(client.clientid);
			                $('#editClientManagerModal #editManagerId').val(client.id);
			                $('#editClientManagerModal #editManagerName').val(client.managername);
			                $('#editClientManagerModal #editMobileNo').val(client.mobileno);
			                $('#editClientManagerModal #editEmailId').val(client.emailId);
			                $('#editClientManagerModal #editDesignation').val(client.designation);
			                $('#editClientManagerModal #editDepartmentId').val(client.departmentid).trigger('change');
			                
			                $('#editClientManagerModal').modal('show');
			            } else {
			                alert('Failed to fetch manager details');
			            } 
			        },
			        error: function (err) {
			            console.log('AJAX CALL FAIL');
			            alert('Failed to fetch manager details.');
			        }
			    });
			}

			
			function updateClientManagerDetails() {
			    var formData = $("#editClientManagerDetailsForm").serializeArray();

			    var reminderObject = {};
			    $.each(formData, function(i, v) {
			        reminderObject[v.name] = v.value;
			    });

			    $.ajax({
			        url: "edit-ClientManager", // Update this to your correct endpoint
			        type: "POST",
			        dataType: "json",
			        contentType: "application/json; charset=utf-8",
			        data: JSON.stringify(reminderObject),
			        success: function (data) {

		            if (data.errors.errorCode == "0000") {
			        	//console.log('AJAX SUCCESS',data);
			        	 $('#editClientManagerModal').modal('hide');

			            showNotificationModal('Client Manager Details Updated Successfully ');

		          // 	 alert('Client Manager Details Updated Successfully ');
			       //     location.reload(); 
		            }else {
		                showNotificationModal('Failed to Update Client Manager Details');

				          // alert('Failed to Update Client Manager Details');
		            }
		       },
		       error: function(error) {
		           console.log(error);
		           alert('Failed to Update ');
		       }
			    });
			}
			
			function showNotificationModal(message) {
			    $('#notificationMessage').text(message);
			    $('#notificationModal').modal('show');
			}
			
	</script>
</body>

</html>