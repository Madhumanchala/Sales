<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>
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
										<h5 class="mb-0">Create Client</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="clientList"><i class="bx bx-arrow-back me-1"></i>
														Back </a></li>
											</ul>
										</div>
									</div>
									<div class="card-body mt-4">
										<form action="saveClient" id="userForm"
											onSubmit="return validateClientForm(event)" method="post">
											<div class="row">
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="clientName">Client
															Name </label> <input type="text" class="form-control"
															id="clientName" name="clientName"
															onkeyup="removewaring()" placeholder="Enter Client Name" />
														<span id="clientName-span"></span>
														<div id="suggestion"></div>

													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="clientNation">Client
															Nation </label> <input type="text" class="form-control"
															id="clientNation" name="clientNation"
															onkeyup="removewaring()"
															placeholder="Enter Client Nation" /> <span
															id="clientNation-span"></span>
														<div id="suggestion1"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="Client Location">Client
															Location </label> <input type="text" class="form-control"
															id="clientLocation" name="clientLocation"
															onkeyup="validateAddress()"
															placeholder="Enter Client Location" /> <span
															id="clientLocation-span"></span>
														<div id="suggestion2"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="clientAddress">Client
															Address </label> <input type="text" class="form-control"
															id="clientAddress" name="clientAddress"
															onkeyup="validateAddress()"
															placeholder="Enter Client Address" /> <span
															id="clientAddress-span"></span>
														<div id="suggestion3"></div>
													</div>
												</div>

												<hr>

												<div class="col-lg-12 col-md-12 col-sm-12">
													<h4>Client Manager</h4>
												</div>

												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="name">Manager Name
														</label> <input type="text" class="form-control" id="managername"
															name="clientManagerDetails.managername"
															onkeyup="removewaring()" placeholder="Enter Name" /> <span
															id="managername-span"></span>
														<div id="suggestion4"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="mobile">Mobile No</label>
														<div class="input-group">
															<span class="input-group-text">+91</span> <input
																type="text" maxlength="10" class="form-control"
																id="mobileno" name="clientManagerDetails.mobileno"
																onkeyup="removewaring()" placeholder="Enter Mobile" />
														</div>
														<span id="mobileno-span"></span>
														<div id="suggestion5"></div>
													</div>
												</div>

												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="emailId">Email id </label>
														<input type="text" class="form-control" id="emailId"
															name="clientManagerDetails.emailId"
															onkeyup="removewaring()" placeholder="Enter Email id" />
														<span id="emailId-span" class="error-icon"></span>
														<div id="suggestion6"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="designation">Designation
														</label> <input type="text" class="form-control" id="designation"
															name="clientManagerDetails.designation"
															onkeyup="removewaring()" placeholder="Enter Designation" />
														<span id="designation-span"></span>
														<div id="suggestion7"></div>
													</div>
												</div>
												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="department">Department
														</label> <select class="form-control form-select select2"
															id="departmentid" onkeyup="removewaring()"
															name="clientManagerDetails.departmentid">
															<option disabled selected>Select</option>
															<c:forEach items="${departmentList}" var="d">
																<option value='${d.id}'>${d.departmentName}</option>

															</c:forEach>
														</select> <span id="department-span"></span>
													</div>
												</div>
											</div>
											<button type="submit" class="btn btn-primary">Submit</button>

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
	<script src="js/bootstrap-datetimepicker.min.js"></script>

	<script src="js/main.js"></script>-->

	<script type="text/javascript">
		// Validate the client form on submission
		$(document).ready(function () {
    function validateClientForm(event) {
        var isValid = true;

        // Get values and trim whitespace
        var clientName = $("#clientName").val().trim();
        var clientNation = $("#clientNation").val().trim();
        var clientLocation = $("#clientLocation").val().trim();
        var clientAddress = $("#clientAddress").val().trim();

        var managerName = $("#managername").val().trim();
        var mobileNo = $("#mobileno").val().trim();
        var emailId = $("#emailId").val().trim();
        var designation = $("#designation").val().trim();
        var department = $("#departmentid").val();

        // Clear previous error messages
        $(".error-message").text("");

        // Validate Client Fields
        if (clientName === "") {
            showError("clientName-span", "Please enter Client Name");
            isValid = false;
        }
        if (clientNation === "") {
            showError("clientNation-span", "Please enter Client Nation");
            isValid = false;
        }
        if (clientLocation === "") {
            showError("clientLocation-span", "Please enter Client Location");
            isValid = false;
        }
        if (clientAddress === "") {
            showError("clientAddress-span", "Please enter Client Address");
            isValid = false;
        }

        // Validate Client Manager Fields
        if (managerName === "") {
            showError("managername-span", "Please enter Manager Name");
            isValid = false;
        }

        // Validate mobile number: must be 10 digits and start with 6, 7, 8, or 9
        if (mobileNo === "" || !/^[6-9]\d{9}$/.test(mobileNo)) {
            showError("mobileno-span", "Please enter a valid 10-digit Mobile No.");
            isValid = false;
        }

        // Validate email format
        if (emailId === "" || !isValidEmail(emailId)) {
            showError("emailId-span", "Please enter a valid Email ID");
            isValid = false;
        }

        // Validate designation
        if (designation === "") {
            showError("designation-span", "Please enter Designation");
            isValid = false;
        }

        // Validate department dropdown
        if (!department || department === "Select") {
            showError("department-span", "Please select a Department");
            isValid = false;
        } else {
            clearError("department-span");
        }

        // Prevent form submission if validation fails
        if (!isValid) {
            event.preventDefault();
        }

        return isValid;
    }

    // Utility function to check valid email format
    function isValidEmail(email) {
        var emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return emailPattern.test(email);
    }

    // Function to show error messages
    function showError(spanId, message) {
        $("#" + spanId).text(message).css("color", "red").addClass("error-message");
    }

    // Function to clear error messages
    function clearError(spanId) {
        $("#" + spanId).text("").removeClass("error-message");
    }

    // Clear errors when user types in input fields
    $(".form-control").on("input", function () {
        var fieldId = $(this).attr("id");
        $("#" + fieldId + "-span").text("");
    });

    // Show error only when the user leaves (blur) an empty input field
    $(".form-control").on("blur", function () {
        var fieldId = $(this).attr("id");
        var fieldValue = $(this).val().trim();

        if (fieldValue === "") {
            var errorMessage = "";
            switch (fieldId) {
                case "clientName":
                    errorMessage = "Please enter Client Name";
                    break;
                case "clientNation":
                    errorMessage = "Please enter Client Nation";
                    break;
                case "clientLocation":
                    errorMessage = "Please enter Client Location";
                    break;
                case "clientAddress":
                    errorMessage = "Please enter Client Address";
                    break;
                case "managername":
                    errorMessage = "Please enter Manager Name";
                    break;
                case "mobileno":
                    errorMessage = "Please enter a valid 10-digit Mobile No. starting with 6,7,8 or 9";
                    break;
                case "emailId":
                    errorMessage = "Please enter a valid Email ID";
                    break;
                case "designation":
                    errorMessage = "Please enter Designation";
                    break;
            }
            showError(fieldId + "-span", errorMessage);
        }
    });

    // Clear error messages when user selects an option from dropdowns
    $("#departmentid").on("change", function () {
        clearError("department-span");
    });

    // Attach validation function to form submission
    $("#userForm").on("submit", function (event) {
        return validateClientForm(event);
    });

    // Optional function to remove all warnings
    function removeWarnings() {
        $(".error-message").text("");
    }
});

		/*=============================================  javascript Valiadtion================================================================ */

		$("#clientName").on(
				"input",
				function() {
					var name = $(this).val();
					var maxLength = 30;

					// Allow only alphabets and single spaces
					var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
					.replace(/\s+/g, ' ') // Replace multiple spaces with a single space
					.trim(); // Remove leading & trailing spaces

					if (name !== cleanedName) {
						$(this).val(cleanedName);
						$("#suggestion").text(
								"Only alphabets allowed.")
								.css("color", "red");
						clearSuggestion("suggestion");
					} else if (cleanedName.length > maxLength) {
						$(this).val(cleanedName.substring(0, maxLength));
						$("#suggestion").text("Max 30 characters allowed.")
								.css("color", "red");
						clearSuggestion("suggestion");
					} else {
						$("#suggestion").text("");
					}
				});

		$("#clientNation").on(
				"input",
				function() {
					var name = $(this).val();
					var maxLength = 20;

					// Allow only alphabets and single spaces
					var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
					.replace(/\s+/g, ' ') // Replace multiple spaces with a single space
					.trim(); // Remove leading & trailing spaces

					if (name !== cleanedName) {
						$(this).val(cleanedName);
						$("#suggestion1").text(
								"Only alphabets allowed.")
								.css("color", "red");
						clearSuggestion("suggestion");
					} else if (cleanedName.length > maxLength) {
						$(this).val(cleanedName.substring(0, maxLength));
						$("#suggestion1").text("Max 20 characters allowed.")
								.css("color", "red");
						clearSuggestion("suggestion1");
					} else {
						$("#suggestion1").text("");
					}
				});

		$("#clientLocation").on(
				"input",
				function() {
					var name = $(this).val();
					var maxLength = 25;

					// Allow only alphabets and single spaces
					var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
					.replace(/\s+/g, ' '); // Replace multiple spaces with a single space
				//	.trim(); // Remove leading & trailing spaces

					if (name !== cleanedName) {
						$(this).val(cleanedName);
						$("#suggestion2").text(
								"Only alphabets allowed.")
								.css("color", "red");
						clearSuggestion("suggestion2");
					} else if (cleanedName.length > maxLength) {
						$(this).val(cleanedName.substring(0, maxLength));
						$("#suggestion2").text("Max 25 characters allowed.")
								.css("color", "red");
						clearSuggestion("suggestion2");
					} else {
						$("#suggestion2").text("");
					}
				});

		$("#clientAddress")
				.on(
						"input",
						function(event) {
							var address = $(this).val();
							var maxLength = 100;

							// Allow alphabets, numbers, spaces, and common address symbols (, . - / #)
							var cleanedAddress = address.replace(
									/[^a-zA-Z0-9 ,.\-/#]/g, ''); // Remove unwanted characters

							// Validation message (Only if input contains invalid characters)
							if (address !== cleanedAddress) {
								$("#suggestion3")
										.text(
												"Only alphabets, numbers, and , . - / # allowed.")
										.css("color", "red");
								clearSuggestion("suggestion3");
							} else {
								$("#suggestion3").text("");
							}

							// Allow backspace and enforce max length
							if (cleanedAddress.length > maxLength) {
								$(this).val(
										cleanedAddress.substring(0, maxLength));
								$("#suggestion3").text(
										"Max 100 characters allowed.").css(
										"color", "red");
								clearSuggestion("suggestion3");
							}
						});

		$("#managername").on(
				"input",
				function() {
					var name = $(this).val();
					var maxLength = 30;

					// Allow only alphabets and single spaces
					var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
					.replace(/\s+/g, ' ') // Replace multiple spaces with a single space
					.trim(); // Remove leading & trailing spaces

					if (name !== cleanedName) {
						$(this).val(cleanedName);
						$("#suggestion4").text(
								"Only alphabets allowed.")
								.css("color", "red");
						clearSuggestion("suggestion4");
					} else if (cleanedName.length > maxLength) {
						$(this).val(cleanedName.substring(0, maxLength));
						$("#suggestion4").text("Max 35 characters allowed.")
								.css("color", "red");
						clearSuggestion("suggestion4");
					} else {
						$("#suggestion4").text("");
					}
				});

		$("#mobileno").on(
				"input",
				function() {
					var mobileNumber = $(this).val();

					// Remove non-numeric characters
					var cleanedNumber = mobileNumber.replace(/\D/g, '');

					// Limit to exactly 10 digits
					if (cleanedNumber.length > 10) {
						cleanedNumber = cleanedNumber.substring(0, 10);
					}

					// Set cleaned number back to input field
					$(this).val(cleanedNumber);
					$("#suggestion5").text(""); // Clear error message

					if (cleanedNumber.length < 10) {
						$("#suggestion5").text("").css("color", "red");
						clearSuggestion("suggestion5");
					} else if (!/^[6789]\d{9}$/.test(cleanedNumber)) {
						$("#suggestion5").text(
								"Phone number must start with 6, 7, 8, or 9.")
								.css("color", "red");
						clearSuggestion("suggestion5");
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

							var suggestion = $("#suggestion6");
							var emailField = $(this);
							var errorIcon = $("#emailId-span");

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

		$("#designation").on(
				"input",
				function() {
					var name = $(this).val();
					var maxLength = 45;

					// Allow only alphabets and single spaces
					var cleanedName = name.replace(/[^a-zA-Z\s]/g, '') // Remove numbers & special characters
					.replace(/\s+/g, ' ') // Replace multiple spaces with a single space
					.trim(); // Remove leading & trailing spaces

					if (name !== cleanedName) {
						$(this).val(cleanedName);
						$("#suggestion7").text(
								"Only alphabets allowed.")
								.css("color", "red");
						clearSuggestion("suggestion7");
					} else if (cleanedName.length > maxLength) {
						$(this).val(cleanedName.substring(0, maxLength));
						$("#suggestion7").text("Max 45 characters allowed.")
								.css("color", "red");
						clearSuggestion("suggestion7");
					} else {
						$("#suggestion7").text("");
					}
				});
	</script>
</body>

</html>