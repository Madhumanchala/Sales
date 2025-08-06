<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<html lang="en" class="light-style   ">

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
										<h5 class="mb-0">Create User</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="userList"><i class="bx bx-arrow-back me-1"></i>
														Back </a></li>
											</ul>
										</div>
									</div>
									<div class="card-body mt-4">
										<form action="saveUser" id="userForm" onSubmit="return validateUserDetailsForm()"
											 method="post">
											<div class="row">


												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required" for="name">First Name
														</label> <input type="text" class="form-control" id="firstName"
															name="firstName" onkeyup="removewaring()"
															placeholder="Enter First Name" />
															<span id="firstName-span"></span>
															<div id="suggestion"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required"  for="name">Last Name
														</label> <input type="text" class="form-control" id="lastName"
															name="lastName" onkeyup="removewaring()"
															placeholder="Enter Last Name" />
															<span id="lastName-span"></span>
															<div id="suggestion1"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required" for="mobile">Mobile No</label> <input
															type="text" maxlength="10" class="form-control" id="mobileno"
															name="mobileNo" onkeyup="removewaring()"
															placeholder="Enter Mobile" />
															<span id="mobileno-span"></span>
															<div id="suggestion2"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required" for="emailId" >Email id </label>
														<input type="text" class="form-control" id="emailId"
															name="emailId" onchange="return isSpclCharEmail(this)" onkeyup="removewaring()"
															placeholder="Enter Email id" />
															<span id="emailId-span"></span>
															<div id="suggestion20"></div>
													</div>
												</div>
												<!-- <div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required" for="emailId">Password </label>
														<input type="password" class="form-control" id="password" onkeyup="removewaring()"
															name="password"  	placeholder="Enter Password" />
															<span id="password-span"></span>
													</div>
												</div> -->
												
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required"  for="Country">Country
															</label> <select class="form-control form-select select2"
															id="country"  onkeyup="removewaring()"
															name="country">
															<option>Select </option>
															<c:forEach items="${countryList}" var="d">
																<option value='${d.id}'>${d.countryName}</option>
	
															</c:forEach>
														</select>
														<span id="country-span"></span>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label required" for="Role">Role
															</label> <select class="form-control form-select select2"
															id="role"  onkeyup="removewaring()"
															name="role">
															<option>Select</option>
															<c:forEach items="${roleList}" var="d">
																<option value='${d.roleId}'>${d.roleName}</option>

															</c:forEach>
														</select>
																<span id="role-span"></span>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
												<div id="zonefield"
													style="display: none;">
													<div class="form-group">
														<label class="form-label" for="Zone">Zone
															</label> <select class="form-control form-select select2"
															id="zone"
															name="zone">
															<option disabled selected>Select Zone</option>
															<c:forEach items="${zoneList}" var="d">
																<option value='${d.id}'>${d.zoneName}</option>

															</c:forEach>
														</select>
													</div>
													</div>
												</div>
												
												<%-- <div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="Role">Manager
															</label> <select class="form-control form-select select2"
															id="managerId"
															name="managerId">
															<option disabled selected>Select Manager</option>
															<c:forEach items="${managerList}" var="d">
																<option value='${d.id}'>${d.managerName}</option>

															</c:forEach>
														</select>

													</div>
												</div> --%>
												
												<div class="col-lg-6 col-md-6 col-sm-6">
												<div id="managerfield"
													style="display: none;">
													<div class="form-group">
														<label class="form-label" for="Role">Manager </label> <select
															class="form-control form-select select2" id="managerId"
															name="managerId">
															<option disabled selected>Select Manager</option>
														</select>
													</div>
													</div>
												</div>
												
											</div>
											<div class="text-end">
											<button  type="submit" class="btn btn-primary">Submit</button>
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



	<!-- Core JS 
	<script src="js/jquery.js"></script>
	<script src="js/popper.js"></script>
	<script src="js/bootstrap.js"></script>
	<script src="js/helpers.js"></script>
	<script src="js/perfect-scrollbar.js"></script>
	<script src="js/menu.js"></script>
	<script src="js/select2.js"></script>
	<script src="js/moment.min.js"></script>
	<script src="js/bootstrap-datetimepicker.min.js"></script> -->

	<script src="js/main.js"></script>
	
	<script type="text/javascript">
    $(document).ready(function () {
        // On change of status dropdown
        $('#role').on('change', function () {
            var selectedStatus = $(this).val();

            // Check if the selected status is "Proposal Submitted" (ID = 3)
            if (selectedStatus == 'CH') {  // Replace '3' with the actual ID of "Proposal Submitted"
                $('#zonefield').hide();
                $('#managerfield').hide(); // Show the file upload section
            } else {
                $('#zonefield').show();
                $('#managerfield').show(); // Hide the file upload section
            }
        });

        // Trigger the change event on page load in case the status is pre-selected
        $('#role').trigger('change');
    });
</script>

	<script type="text/javascript">
		/* function validateUserDetailsForm() {
            var country = document.getElementById("country").value;

			var firstName = $("#firstName").val();
			var lastName = $("#lastName").val();
			var mobileno = $("#mobileno").val();
			var emailId = $("#emailId").val();
			var password = $("#password").val();
			//var country = $("#country").val();
			var role = $("#role").val();
	
			if (document.getElementById('firstName').value == "") {
                document.getElementById("firstName-span").innerHTML = "Please Enter FirstName";
                document.getElementById("firstName-span").style.color = "Red";
                return false;
            }
            if (document.getElementById('lastName').value == "") {
                document.getElementById("lastName-span").innerHTML = "Please Enter LastName";
                document.getElementById("lastName-span").style.color = "Red";
                return false;
            }
            
            if (document.getElementById('mobileno').value == "") {
                document.getElementById("mobileno-span").innerHTML = "Please Enter Mobileno";
                document.getElementById("mobileno-span").style.color = "Red";
                return false;
            }
            if (document.getElementById('emailId').value == "") {
                document.getElementById("emailId-span").innerHTML = "Please Enter EmailId";
                document.getElementById("emailId-span").style.color = "Red";
                return false;
            }
            if (document.getElementById('password').value == "") {
                document.getElementById("password-span").innerHTML = "Please Enter Password";
                document.getElementById("password-span").style.color = "Red";
                return false;
            }
            if (document.getElementById('country').value === "Select") {
                document.getElementById("country-span").innerHTML = "Please Select country";
                document.getElementById("country-span").style.color = "Red";
                return false;
            }
            if (document.getElementById('role').value === "Select") {
                document.getElementById("role-span").innerHTML = "Please Select role";
                document.getElementById("role-span").style.color = "Red";
                return false;
            }
			return true;
		}
		
		$("#mobileno").on("input", function() {
			var budget = $(this).val();
			if (!/^\d*$/.test(budget)) {
				$(this).val(budget.replace(/[^\d]/g, '')); // Remove non-numeric characters
			}
		}); */
		
		/*  function isSpclCharEmail(obj) {
	            var x = obj.value;
	            var atpos = x.indexOf("@");
	            var dotpos = x.lastIndexOf(".");
	            if (atpos < 1 || dotpos < atpos + 2 || dotpos + 2 >= x.length) {
	                document.getElementById("client1").innerHTML = "Please Enter valid email ID";
	                document.getElementById("client1").style.color = "Red";
	                obj.focus();
	                return false;
	            }
	        } */
		 
		/*  function removewaring() {
	            document.getElementById("firstName-span").innerHTML = "";
	            document.getElementById("lastName-span").innerHTML = "";
	            document.getElementById("mobileno-span").innerHTML = "";
	            document.getElementById("emailId-span").innerHTML = "";
	            document.getElementById("password-span").innerHTML = "";
	            document.getElementById("country-span").innerHTML = "";
	            document.getElementById("role-span").innerHTML = "";
	        }
 */
		 $('#role').on('change', function () {
			    var selectedRole = $(this).val();
			    var isZonalHead = selectedRole === 'ZH';  // Check if the selected role is ZH
			    var isBDE = selectedRole === 'BDE';  // Check if the selected role is BDE
			});
		 
		 
		   $('#zone').on('change', function () {

			   var selectedRole = $('#role').val(); // Get selected role
			    console.log("Selected Zone:", selectedZone);
			    
			    var selectedZone = $(this).val();
			    console.log("Selected Zone:", selectedZone);

			    if (selectedZone) {
	                    $.ajax({
			            url: 'getManagerByZone',
			            type: 'POST',
			            contentType: 'application/json',
			            data: JSON.stringify({ zone: selectedZone }),
			            success: function (response) {
			                console.log("Response Data:", response);
			                $('#managerId').empty().append('<option disabled selected>Select Manager</option>');
			                
			                // Filter managers based on the selected role
			                var filteredManagers = response;
			                if (selectedRole === 'ZH') {
			                    // Show only managers with role 'CH' when 'ZH' is selected
			                    filteredManagers = response.filter(function(manager) {
			                        return manager.role === 'CH';
			                    });
			                } else if (selectedRole === 'BDE') {
			                    // Show only managers with role 'ZH' when 'BDE' is selected
			                    filteredManagers = response.filter(function(manager) {
			                        return manager.role === 'ZH';
			                    });
			                }

			                // Populate the manager dropdown
			                $.each(filteredManagers, function (index, value) {
			                    $('#managerId').append(
			                        $('<option>', {
			                            value: value.id,
			                            text: value.firstName + ' ' + value.lastName,
			                        })
			                    );
			                });

			                // Show a message if no managers are available
			                if (filteredManagers.length === 0) {
			                    $('#managerId').append('<option disabled selected>No managers available</option>');
			                }
			            },
			            
			            error: function (xhr, status, error) {
			                console.error("Error in AJAX Request:", status, error);
			            }
			        });
			    } else {
			        $('#managerId').empty().append('<option disabled selected>No managers available</option>');
			    }
			});

		   
	</script>
	
	
	<script>
	function validateUserDetailsForm(event) {
	    var isValid = true;

	    var firstName = $("#firstName").val().trim();
	    var lastName = $("#lastName").val().trim();
	    var mobileno = $("#mobileno").val().trim();
	    var emailId = $("#emailId").val().trim();
	    var role = $("#role").val();
	    var zone = $("#zone").val();
	    var country = $("#country").val();
	    var managerId = $("#managerId").val();

	    // Clear previous error messages
	    $(".error-message").text("");

	    // Validate fields
	    if (firstName === "") {
	        showError("firstName-span", "Please enter First Name");
	        isValid = false;
	    }

	    if (lastName === "") {
	        showError("lastName-span", "Please enter Last Name");
	        isValid = false;
	    }

	    if (mobileno === "" || !/^\d{10}$/.test(mobileno)) {
	        showError("mobileno-span", "Please enter a valid 10-digit Mobile No.");
	        isValid = false;
	    }

	    if (emailId === "" || !isValidEmail(emailId)) {
	        showError("emailId-span", "Please enter a valid Email ID");
	        isValid = false;
	    }

	    if (managerId === "" || managerId === "Select" || managerId === null) {
	        showError("managerId-span", "Please select a Manager");
	        isValid = false;
	    }

	    if (role === "" || role === "Select" || role === null) {
	        showError("role-span", "Please select a Role");
	        isValid = false;
	    }

	    if (zone === "" || zone === "Select" || zone === null) {
	        showError("zone-span", "Please select a Zone");
	        isValid = false;
	    }

	    if (country === "" || country === "Select" || country === null) {
	        showError("country-span", "Please select a Country");
	        isValid = false;
	    }
	    
	   

	    // Prevent form submission if validation fails
	    if (!isValid) {
	        event.preventDefault();
	    }

	    return isValid;
	}

	// Function to check valid email format
	function isValidEmail(email) {
	    var emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
	    return emailPattern.test(email);
	}

	// Show error message
	function showError(spanId, message) {
	    $("#" + spanId).text(message).css("color", "red").addClass("error-message");
	}

	// Clear error message when user starts typing (for text inputs)
	$(".form-control").on("input", function () {
	    var fieldId = $(this).attr("id");
	    $("#" + fieldId + "-span").text("");
	});
	
	$(".form-control").on("input blur", function () {
	    var fieldId = $(this).attr("id");
	    var fieldValue = $(this).val().trim();

	    if (fieldValue === "") {
	        var errorMessage = "";
	        if (fieldId === "firstName") errorMessage = "Please enter Client Name";
	        else if (fieldId === "lastName") errorMessage = "Please enter Client Nation";
	       
	        else if (fieldId === "emailId") errorMessage = "Please enter Manager Name";
	        else if (fieldId === "mobileno") errorMessage = "Please enter a valid 10-digit Mobile No.";
	       
	        showError(fieldId + "-span", errorMessage);
	    } else {
	        $("#" + fieldId + "-span").text(""); // Remove error when input is valid
	    }
	});

	// Clear error message when user selects an option (for dropdowns)
	$(".form-select").on("change", function () {
	    var fieldId = $(this).attr("id");
	    $("#" + fieldId + "-span").text("");
	});

	// Attach validation to form submission
	$("#userForm").on("submit", function (event) {
	    return validateUserDetailsForm(event);
	});

	// Function to remove all warning messages manually (if needed)
	function removeWarnings() {
	    $(".error-message").text("");
	}

		 
		 
		 
		 /*===================================================== validation js=====================================================  */
		 
$(document).ready(function () {
    let errorTimeout;

    // Function to clear error messages after 5 seconds
    function clearSuggestion(id) {
        clearTimeout(errorTimeout);
        errorTimeout = setTimeout(function () {
            $("#" + id).text("");
        }, 5000);
    }

    // First Name Validation
    $("#firstName").on("input", function () {
        var name = $(this).val();
        var maxLength = 30;

        // Allow only alphabets and single spaces
        var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
                              .replace(/\s+/g, ' ')       // Replace multiple spaces with a single space
                              .trim();                    // Remove leading & trailing spaces

        if (name !== cleanedName) {
            $(this).val(cleanedName);
            $("#suggestion").text("Only alphabets and single spaces allowed.").css("color", "red");
            clearSuggestion("suggestion");
        } else if (cleanedName.length > maxLength) {
            $(this).val(cleanedName.substring(0, maxLength));
            $("#suggestion").text("Max 30 characters allowed.").css("color", "red");
            clearSuggestion("suggestion");
        } else {
            $("#suggestion").text("");
        }
    });

    // Last Name Validation
    $("#lastName").on("input", function () {
        var name = $(this).val();
        var maxLength = 35;

        // Allow only alphabets and single spaces
        var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
                              .replace(/\s+/g, ' ')       // Replace multiple spaces with a single space
                              .trim();                    // Remove leading & trailing spaces

        if (name !== cleanedName) {
            $(this).val(cleanedName);
            $("#suggestion1").text("Only alphabets and single spaces allowed.").css("color", "red");
            clearSuggestion("suggestion1");
        } else if (cleanedName.length > maxLength) {
            $(this).val(cleanedName.substring(0, maxLength));
            $("#suggestion1").text("Max 35 characters allowed.").css("color", "red");
            clearSuggestion("suggestion1");
        } else {
            $("#suggestion1").text("");
        }
    });

    // Mobile Number Validation
    $("#mobileno").on("input", function () {
        var mobileNumber = $(this).val();

        // Remove non-numeric characters
        var cleanedNumber = mobileNumber.replace(/\D/g, '');

        // Limit to exactly 10 digits
        if (cleanedNumber.length > 10) {
            cleanedNumber = cleanedNumber.substring(0, 10);
        }

        // Set cleaned number back to input field
        $(this).val(cleanedNumber);
        $("#suggestion2").text(""); // Clear error message

        if (cleanedNumber.length < 10) {
            $("#suggestion2").text("Phone number must be exactly 10 digits.").css("color", "red");
            clearSuggestion("suggestion2");
        } else if (!/^[6789]\d{9}$/.test(cleanedNumber)) {
            $("#suggestion2").text("Phone number must start with 6, 7, 8, or 9.").css("color", "red");
            clearSuggestion("suggestion2");
        }
    });

    // Form Submission Validation
    $("#userForm").on("submit", function (event) {
        var mobileNumber = $("#mobileno").val();
        var cleanedNumber = mobileNumber.replace(/\D/g, ''); // Remove non-numeric characters

        if (cleanedNumber.length !== 10 || !/^[6789]\d{9}$/.test(cleanedNumber)) {
            event.preventDefault(); // Prevent form submission
            $("#suggestion2").text("").css("color", "red");
            return false;
        }
        return true;
    });

    // Email Validation
    $("#emailId").on("input", function () {
        var email = $(this).val();
        var emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        var minLength = 6;
        var maxLength = 255;

        var suggestion = $("#suggestion20");
        var emailField = $(this);
        var errorIcon = $("#errorIcon");

        // Reset styles before validation
        emailField.css("border-color", "").removeClass("invalid-email");
        errorIcon.hide();
        suggestion.text("");

        if (email.length < minLength) {
            emailField.addClass("invalid-email");
            errorIcon.show();
            suggestion.text("Email must be at least 6 characters long.").css("color", "red");
            clearSuggestion("suggestion20");
            return;
        } else if (email.length > maxLength) {
            emailField.addClass("invalid-email");
            errorIcon.show();
            suggestion.text("Email cannot exceed 255 characters.").css("color", "red");
            $(this).val(email.substring(0, maxLength));
            clearSuggestion("suggestion20");
            return;
        } else if (!emailPattern.test(email)) {
            emailField.addClass("invalid-email");
            errorIcon.show();
            suggestion.text("Please enter a valid email in the format: name@domain.com").css("color", "red");
            clearSuggestion("suggestion20");
        }
    });
});

	
	
	
	
	
	
	</script>
</body>

</html>