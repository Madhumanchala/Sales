<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>
<!DOCTYPE html>
<html lang="en">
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
<link rel="stylesheet" href="css/datatables.bootstrap5.css" />
<link rel="stylesheet" href="css/style.css" />

</head>

<body>
	<%@include file="header.jsp"%>
	<div class="layout-wrapper layout-content-navbar">
		<div class="layout-container">

			<div class="layout-page">
				<%-- 				<%@include file="navbar.jsp"%> --%>

				<div class="content-wrapper">
					<div class="container-xxll flex-grow-1 container-p-y rightprofile">
						<div class="row">

							<div class="col-xxl">
								<div class="card mb-4 pb-3">
									<div
										class="card-header d-flex align-items-center justify-content-between mb-0">
										<h5 class="mb-0">Zone List</h5>
		
										<div class="col-lg-6 col-md-6 col-sm-6">

											<span class="addClient" data-bs-toggle="modal"
												data-bs-target="#addClientManagermodal"> <a href="#">
													<i class="bx bx-plus"></i> Add Zone
											</a>
											</span>
										</div>

									</div>

										<div class="table-responsive1">
									<div id="no-more-tables">
								<table id="reminderList" class="table tablelist leadList" style="width: 100%;" >
											<thead>
												<tr>
													<th>zoneName </th>
													<!-- <th>Action</th> -->
												</tr>
											</thead>
											<tbody>
												<c:forEach items="${allZones}" var="r">
												<tr>
														<td data-title="zoneName">${r.zoneName}</td>
														
											<%-- <td data-title="Action">
										<div class="d-flex">
							<div class="form-check form-switch ms-2">
						      <input class="form-check-input user-status-toggle" data-user-id="${r.id}" type="checkbox" role="switch"  ${r.status eq 1? 'checked':''}  > 
						      <span class="status-text ms-2">${r.status eq 1 ? 'Active' : 'Inactive'}</span>
						   </div>
						   </div>
						   </td>	 --%>
						   </tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
								</div>

							</div>

						</div>
					</div>


					<!-- Modal addClientManagermodal -->
					<div class="modal fade" id="addClientManagermodal"
						data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
						aria-labelledby="addClientManagermodalLabel" aria-hidden="true">
						<div class="modal-dialog">
							<div class="modal-content">
								<form id="zoneDetailsForm">
									<div class="modal-header">
										<h1 class="modal-title fs-3" id="addClientManagermodalLabel">Add
											New Zone</h1>
										<button type="button" id="closeAddClientManagermodal"
											class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
									</div>
									<div class="modal-body">
										<div class="row">
											<div class="col-lg-12 col-md-12 col-sm-12">
												<div class="form-group">
													<label class="form-label" for="name">Zone Name </label> <input
														type="text" class="form-control" id="zoneName"
														name="zoneName" placeholder="zone Name" />
													<div id="zoneNameError" class="text-danger mt-2"></div>
													<div id="suggestion"></div>
												</div>
											</div>

										</div>
									</div>
									<div class="modal-footer">
										<button type="button" class="btn btn-primary "
											onclick="saveZoneDetails()">Submit</button>
									</div>
								</form>
							</div>
						</div>
					</div>

						<%@include file="footer.jsp"%>
					<div class="content-backdrop fade"></div>
				</div>
			</div>
		</div>
		<div class="layout-overlay layout-menu-toggle"></div>
	</div>



<!-- Notification Modal -->
 <div class="modal fade" id="notificationModal" tabindex="-6" aria-labelledby="notificationModalLabel" aria-hidden="true">
    <div class="modal-dialog" style="max-width:320px;">
        <div class="modal-content text-center">
            <div class="modal-header justify-content-center">
                <h5 class="modal-title" id="notificationModalLabel"></h5>
              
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
 
 
 <!-- Confirmation Modal -->
<div class="modal fade" id="confirmationModal" tabindex="-1" aria-labelledby="confirmationModalLabel" aria-hidden="true">
    <div class="modal-dialog" style="max-width: 320px;">
        <div class="modal-content text-center">
            <div class="modal-header justify-content-center">
                <h5 class="modal-title" id="confirmationModalLabel"></h5>
            </div>
            <div class="modal-body">
                <p id="confirmationMessage"></p>
            </div>
            <div class="modal-footer justify-content-center">
                <button type="button" class="btn btn-secondary" id="cancelButton">Cancel</button>
                <button type="button" class="btn btn-primary" id="confirmButton">Confirm</button>
            </div>
        </div>
    </div>
</div>
 


	<script>
		$(document).ready(function() {
			$(".active").removeClass("active");
			$("#leadsNavid").addClass("active");
		});
	</script>
	
	
		<script>
		function saveZoneDetails() {
			var formData = $("#zoneDetailsForm").serializeArray();
			if (!validateZoneDetailsForm()) {
				return;
			}

			var loginFormObjectt = {};
			$.each(formData, function(i, v) {
				loginFormObjectt[v.name] = v.value;
			});

			console.log(loginFormObjectt);
			$.ajax({
				url : "save-Zone",
				type : "POST",
				dataType : "json",
				contentType : "application/json; charset=utf-8",
				data : JSON.stringify(loginFormObjectt),
				success : function(result) {
		        	 $('#addClientManagermodal').modal('hide');
		             showNotificationModal('Zone details saved!');
								},
				error : function(err) {
		            showNotificationModal('Fail to save zone details!');
				}
			});
		}
		</script>
		
		<script>
		/* function validateZoneDetailsForm() {
			var zoneName = $("#zoneName").val();
			var isValid = true;

			$("#zoneNameError").text("");
			if (zoneName == null || zoneName.trim() == "") {
				$("#zoneNameError").text("Zone Name is required.");
				isValid = false;
			} 
			return isValid;
		} */
		
		function showNotificationModal(message) {
		    $('#notificationMessage').text(message);
		    $('#notificationModal').modal('show');
		}
		
	</script>
	
	<!-- <script type="text/javascript">
	
	
	 $('.user-status-toggle').change(function() {
		 console.log($(this).attr('data-user-id'));
		 
	        
	        var userId = $(this).attr('data-user-id');
	        var status = $(this).is(':checked') ? 1 : 0;
	        
	        if (status === 0) { // If user is trying to deactivate the zone
	            // Show a confirmation message
	            
	            showNotificationModal('Zone details saved!');
	            var confirmDeactivate = confirm('Are you sure you want to inactivate this zone? All employees of this zone will be inactivated.');

	            if (!confirmDeactivate) {
	                // If the user clicks "No", revert the checkbox back to active and exit the function
	                $(this).prop('checked', true);
	                return;
	            }
	        }
	        
	        // Update the status text
	        var statusText = status === 1 ? 'Active' : 'Inactive';
	        $(this).siblings('.status-text').text(statusText);
	        var loginFormObject = {};
	        loginFormObject['status'] = status;
	        loginFormObject['id'] = $(this).attr('data-user-id');
	        
			$.ajax({
						url : "changeZoneStatus",
						type : "POST",
						dataType : "json",
						contentType : "application/json; charset=utf-8",
						data : JSON.stringify(loginFormObject),
						success : function(result) {
							console.log(result);
							
						},
						error : function(err) {
						}
					});
	    });
	
	</script> -->
	
	<script type="text/javascript">
	
	function showConfirmationModal(message, onConfirm, onCancel) {
	    $('#confirmationMessage').text(message);

	    // Show the modal
	    $('#confirmationModal').modal('show');

	    // Handle Confirm button click
	    $('#confirmButton').off('click').on('click', function() {
	        $('#confirmationModal').modal('hide');
	        if (typeof onConfirm === 'function') {
	            onConfirm();
	        }
	    });

	    // Handle Cancel button click
	    $('#cancelButton').off('click').on('click', function() {
	        $('#confirmationModal').modal('hide');
	        if (typeof onCancel === 'function') {
	            onCancel();
	        }
	    });
	}

	
    $('.user-status-toggle').change(function() {
        console.log($(this).attr('data-user-id'));

        var userId = $(this).attr('data-user-id');
        var status = $(this).is(':checked') ? 1 : 0;

        if (status === 0) { // If user is trying to deactivate the zone
            // Show the custom modal and wait for user confirmation
            showConfirmationModal(
                'Are you sure you want to inactivate this zone? All employees of this zone will be inactivated.',
                () => {
                    // If user confirms deactivation
                    updateZoneStatus(userId, status, $(this));
                },
                () => {
                    // If user cancels, revert the checkbox back to active
                    $(this).prop('checked', true);
                }
            );
            return;
        }

        // If status is active, proceed with updating
        updateZoneStatus(userId, status, $(this));
    });

    function updateZoneStatus(userId, status, checkboxElement) {
        // Update the status text
        var statusText = status === 1 ? 'Active' : 'Inactive';
        checkboxElement.siblings('.status-text').text(statusText);

        var loginFormObject = {
            status: status,
            id: userId
        };

        $.ajax({
            url: "changeZoneStatus",
            type: "POST",
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            data: JSON.stringify(loginFormObject),
            success: function(result) {
                console.log(result);
            },
            error: function(err) {
                console.error(err);
            }
        });
    }
</script>


<script type="text/javascript">

function validateZoneDetailsForm(event) { 
    var zoneName = $("#zoneName").val().trim();
    var maxLength = 30;
    var isValid = true;

    $("#zoneNameError").text(""); // Clear previous errors

    // Check if Zone Name is empty
    if (zoneName === "") {
        $("#zoneNameError").text("Zone Name is required.").css("color", "red");
        isValid = false;
    }

    // If validation fails, prevent form submission
    if (!isValid) {
        event.preventDefault();
    }

    return isValid;
}

// Real-time validation on input
$("#zoneName").on("input", function () {
var name = $(this).val();
var maxLength = 30;

// Allow only alphabets, parentheses, and spaces
var cleanedName = name.replace(/[^a-zA-Z()\s]/g, '');

// Auto-correct invalid input
if (name !== cleanedName) {
$(this).val(cleanedName);
$("#suggestion").text("Only alphabets are allowed.").css("color", "red");

// Clear error after 3 seconds
setTimeout(function () {
    $("#suggestion").text("");
}, 3000);
} 
// Limit max length
else if (cleanedName.length > maxLength) {
$(this).val(cleanedName.substring(0, maxLength));
$("#suggestion").text("Max " + maxLength + " characters allowed.").css("color", "red");

// Clear error after 3 seconds
setTimeout(function () {
    $("#suggestion").text("");
}, 3000);
} 
else {
$("#suggestion").text(""); // ✅ Clear error when input is valid
}
});
</script>
	
	

</body>
</html>
