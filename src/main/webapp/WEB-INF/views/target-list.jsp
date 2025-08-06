<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec"
	uri="http://www.springframework.org/security/tags"%>`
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
<link rel="stylesheet" href="css/datatables.bootstrap5.css" />

<link rel="stylesheet" href="css/style.css" />

</head>

<body>
	<%@include file="header.jsp"%>
	<div id="loader" style="display: none;">
		<img src="img/loading.gif">
	</div>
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
										<h5 class="mb-0">Target List</h5>

										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="set-target"><i class="bx bx-plus me-1"></i> Add
														Target </a></li>
											</ul>

										</div>

									</div>
									<div class="table-responsive1">
										<div id="no-more-tables">
											<table id="targetList" class="table tablelist leadList"
												style="width: 100%;">

												<thead>
													<tr>
														<th>Financial Year</th>
														<th>Total Target</th>
														<th>Assigned Target</th>
														<th>Unassigned Target</th>
														<th>Create Date</th>
														<th>Modify Date</th>
														<th>Action</th>
													</tr>
												</thead>
												<tbody>
													<c:forEach items="${targetList}" var="client">

														<tr>
															<td data-title="Financial Year">${client.financialYear}</td>
															<td data-title="Total Target">${client.totaltarget}</td>
															<td data-title="Assigned Target">${client.assignedtarget}</td>
															<td data-title="Unassigned Target">${client.unassignedtarget}</td>
															<td data-title="Create Date">${client.createdDate}</td>
															<td data-title="Modify Date">${client.modifyDate}</td>
															<td data-title="Action">
															<%--  <span class="view" data-bs-toggle="modal"
																data-bs-target="#editmodal"
																data-id="${client.financialYear}"> <a href="#"
																	data-bs-toggle="tooltip" data-bs-placement="top"
																	title="View"> <i class="bx bx-show me-1"></i></a>
															</span>   --%>
															
														<%-- 	 <span class="view" data-bs-toggle="modal"
																data-bs-target="#editmodal"
																data-id="${client.financialYear}"  data-status="${client.status}" > <a href="#"
																	data-bs-toggle="tooltip" data-bs-placement="top"
																	title="View"> <i class="bx bx-show me-1"></i></a>
															</span>   --%>
															
															<span class="view1" data-bs-toggle="modal"
															data-id="${client.financialYear}" data-date="${client.createdDate}"  data-status="${client.status}" > <a href="#"
																	data-bs-toggle="tooltip" data-bs-placement="top"
																	title="View"> <i class="bx bx-show me-1"></i></a>
															</span> 
															
															<c:if test="${client.status == 1}">
															<span class="edit" 
															data-id="${client.financialYear}" data-status="${client.status}" ><a
																	href="#" data-bs-toggle="tooltip"
																	data-bs-placement="top" title="Edit"> <i
																	class="bx bx-edit-alt me-1"></i></a></span>
															</c:if>
															
															  
															
																
															</td>

														</tr>
													</c:forEach>
												</tbody>
											</table>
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
</body>


<!-- Modal addClientManagermodal -->
<div class="modal rightmodal targetlistModal fade" id="editmodal"
    data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
    aria-labelledby="editLabel" aria-hidden="true">
    <div class="modal-dialog modal-lg " style="width: 100%;">
        <div class="modal-content">
            <form>
                <div class="modal-header">
                    <div class="targetlistmodalheader">
                        <div class="row">
                            <div class="col-lg-6 col-md-6 col-sm-6 col-6">
                                <p>Financial Year</p>
                                <h5 id="">
                                    <span id="financialYear"></span>
                                </h5>
                            </div>
                            <div class="col-lg-6 col-md-6 col-sm-6 col-6">
                                <p>Total Target</p>
                                <h5>
                                    <i class="fa fa-rupee"></i><span id="totaltarget"></span>
                                </h5>
                            </div>
                        </div>
                    </div>

                    <button type="button" class="btn-close" data-bs-dismiss="modal"
                        aria-label="Close"></button>
                </div>
                <div class="modal-body">

                    <div class="targetlistmodalbox">
                        <div class="row">
                            <div class="col-lg-12 col-md-12 col-sm-12">
                                <div class="totalTarget">
                                    <h3>
                                        Total Target <span class="bg-target" id="totalTarget"><i
                                            class="fa fa-rupee"></i> </span>
                                    </h3>
                                    <div class="d-flex totalAssigned">
                                        <h5 class="mb-0">
                                            Assigned Target <span class="bg-target" id="assignedTarget"><i
                                                class="fa fa-rupee"></i> </span>
                                        </h5>
                                        <h5 class="mb-0">
                                            Unassigned Target <span class="bg-target"
                                                id="unassignedTarget"><i class="fa fa-rupee"></i> </span>
                                        </h5>
                                    </div>
                                </div>
                            </div>
                            <div class="col-lg-4 col-md-4 col-sm-6 col-6">
                                <p> My Target</p>
                                <h5> 
                                <i class="fa fa-rupee"></i><span id="myTarget"></span>
                                </h5>
                            </div>
                            <!-- Dynamic Zones will be inserted here -->
                            <div id="zoneTargetsContainer" class="row"></div>
                        </div>
                    </div>
                    
                    <!--   <div class="targetlistmodalbox">
                        <div class="row">
                            <div class="col-lg-12 col-md-12 col-sm-12">
                                <div class="totalTarget">
                                    <h3>
                                        Total Target <span class="bg-target" id="Zoneid1"><i
                                            class="fa fa-rupee"></i> </span>
                                    </h3>
                                </div>
                            </div>
                           
                            Dynamic Zones will be inserted here
                            <div id="zonelHeadContainer" class="row"></div>
                        </div>
                    </div>
 -->



                </div>
            </form>
        </div>
    </div>
</div>


<script type="text/javascript">
	$(document).ready(function() {
		$('#targetList').dataTable({
			order : [ [ 0, 'desc' ] ]
		});
	});
	
    // Edit Target Code here 
	 $(document).on('click', '.edit', function (e) {
		e.stopPropagation(); // Prevent the row click event
		var financialyear = $(this).data('id');
		var status = $(this).data('status');
		editTarget(financialyear,status);
	});

	/* function editTarget(financialyear) {
		window.location.href = 'editTarget?financialYear=' + financialyear;
	}  */
	
	function editTarget(financialYear,status) {
	    var url = "editTarget"; 

	  
	    var form = document.createElement('form');
	    form.method = 'POST'; 
	    form.action = url; 

	    // Create a hidden input field for 'financialYear' value (same as query parameter in the URL)
	    var financialYearInput = document.createElement('input');
	    financialYearInput.type = 'hidden';
	    financialYearInput.name = 'financialYear'; // The name of the parameter
	    financialYearInput.value = financialYear; // Set the value of financialYear
	    form.appendChild(financialYearInput); // Append the input to the form
	    
	    var statusInput = document.createElement('input');
	    statusInput.type = 'hidden';
	    statusInput.name = 'status'; // Parameter name in the form
	    statusInput.value = status; // Value to be passed
	    form.appendChild(statusInput);

	    // Append the form to the body and submit it
	    document.body.appendChild(form); // Append the form to the DOM
	    form.submit(); // Submit the form (this is equivalent to window.location.href with GET)
	}
	
	
	//
	 $(document).on('click', '.view1', function (e) {
			e.stopPropagation(); // Prevent the row click event
			var financialyear = $(this).data('id');
			var status = $(this).data('status');
			var createdDate = $(this).data('date');
			
			viewTarget(financialyear,status,createdDate);
		});

	 function viewTarget(financialyear,status,createdDate) {
		    var url = "viewTarget"; // The URL to submit the form

		    // Create a form dynamically
		    var form = document.createElement('form');
		    form.method = 'POST'; // Use POST method
		    form.action = url;

		    // Add a hidden input for the 'financialYear' value
		    var yearInput = document.createElement('input');
		    yearInput.type = 'hidden';
		    yearInput.name = 'financialYear'; // Parameter name in the form
		    yearInput.value = financialyear; // Value to be passed
		    form.appendChild(yearInput);
		    
		    var dateInput = document.createElement('input');
		    dateInput.type = 'hidden';
		    dateInput.name = 'createdDate'; // Parameter name in the form
		    dateInput.value = createdDate; // Value to be passed
		    form.appendChild(dateInput);
		    
		    // Add a hidden input for the 'status' value
		    var statusInput = document.createElement('input');
		    statusInput.type = 'hidden';
		    statusInput.name = 'status'; // Parameter name in the form
		    statusInput.value = status; // Value to be passed
		    form.appendChild(statusInput);

		    // Append the form to the body and submit it
		    document.body.appendChild(form);
		    form.submit(); // Submit the form
		}

	
</script>


<script>
	$(document).ready(function() {
		$(".active").removeClass("active");
		$("#targetnavid").addClass("active");
	});

	 $(document).on('click', '.view', function(e) {
	        e.preventDefault();
	        e.stopPropagation(); 

	        var financialYear = $(this).data('id');
	        var status = $(this).data('status');
	        fetchTargetDetails(financialYear,status);
	    });

	    function fetchTargetDetails(financialYear,status) {

	        $.ajax({
	            url: "/sales/getTargetById", 
	            type: "POST",
	            dataType: "json",
	            contentType: "application/json",
	            data: JSON.stringify({ 
	                "financialYear": financialYear,   
	                "status": status	
	            }),
	            success: function(reminder) {
console.log('nor ');
	                console.log(reminder);
	                console.log(reminder.errors);
	                console.log(reminder.financialYear)
	                if (reminder.errors.errorCode == "0000") {

	                    $('#totaltarget').text(reminder.data.totaltarget);
	                    $('#financialYear').text(reminder.data.financialYear);
	                    $('#totalTarget').text(reminder.data.totaltarget);
	                    $('#assignedTarget').text(reminder.data.assignedtarget);
	                    $('#unassignedTarget').text(reminder.data.unassignedtarget);

	                    var myTarget = reminder.data.targetdetails.find(function(targetDetail) {
	                        return targetDetail.role === "CH";
	                    });

	                    if (myTarget) {
	                        $('#myTarget').text(myTarget.target);
	                    } else {
	                        $('#myTarget').text("N/A"); 
	                    }
	                    
	                  /*   $('#zoneTargetsContainer').empty(); */
	                    let targetid = [];
	                    let empid = [];
	                    reminder.data.targetdetails.forEach(function(targetDetail) {
	                        if (targetDetail.zoneId && targetDetail.zoneName) { 
	                            
	                            $('#zoneTargetsContainer').append(
	                                '<div class="col-lg-4 col-md-4 col-sm-6">' +
	                                '<p>' + targetDetail.zoneName + '</p>' +
	                                '<h5><i class="fa fa-rupee"></i> ' + targetDetail.target + '</h5>' +
	                                '</div>'
	                            );
	                            targetid.push(targetDetail.zoneId);
	                            console.log(targetid);
	                        }
	                    });
	                 
	                    $(document).ready(function() {
	                        if (Array.isArray(targetid) && targetid.length > 0) {
	                            targetid.forEach(zoneId => {
            						let zoneContainer = $('<div class="zone-container" id="zone_' + zoneId + '" style="background: #fff; border-radius: 10px; padding: 15px 15px 0px; margin-bottom: 15px;"></div>'); 

	                                reminder.data.targetdetails.forEach(targetDetail => {
	                                    if (targetDetail.zone == zoneId && targetDetail.role === "ZH") {
	                                        zoneContainer.append(
	                                            '<div class="col-lg-4 col-md-4 col-sm-6" style = "">' +
	                                                '<h4>' + targetDetail.zone + ' </h4>' +
	                                                '<p>' + targetDetail.firstName + ' (' + targetDetail.role + ')</p>' +
	                                                '<h5><i class="fa fa-rupee"></i> ' + targetDetail.target + '</h5>' +
	                                            '</div>'
	                                        );

	                                        reminder.data.targetdetails.forEach(bdeDetail => {
	                                            if (bdeDetail.zone == zoneId && bdeDetail.managerId == targetDetail.empId && bdeDetail.role === "BDE") {
	                                                zoneContainer.append(
	                                                    '<div class="col-lg-4 col-md-4 col-sm-6">' +
	                                                        '<p>' + bdeDetail.firstName + ' (' + bdeDetail.role + ')</p>' +
	                                                        '<h5><i class="fa fa-rupee"></i> ' + bdeDetail.target + '</h5>' +
	                                                    '</div>'
	                                                );
	                                            }
	                                        });
	                                    }
	                                });

	                                $('#editmodal .modal-body').append(zoneContainer); 
	                            });
	                        } else {
	                            console.error('No valid zone data found:', targetid);
	                        }
	                    });

	                 
	                 


	                }
	            }
	        });
	    }
</script>


<!-- <script>
	$(document).ready(function() {
		$(".active").removeClass("active");
		$("#targetnavid").addClass("active");
	});

	 $(document).on('click', '.view', function(e) {
	        e.preventDefault();
	        e.stopPropagation(); // Prevent the row click event

	        var financialYear = $(this).data('id');
	        fetchTargetDetails(financialYear);
	    });

	    function fetchTargetDetails(financialYear) {
	        $.ajax({
	            url: "/sales/getTargetById", // Update to your correct endpoint
	            type: "POST",
	            dataType: "json",
	            contentType: "application/json",
	            data: JSON.stringify({
	                "financialYear": financialYear
	            }),
	            success: function(reminder) {
	                console.log(reminder);
	                console.log(reminder.errors);
	                console.log(reminder.financialYear)
	                if (reminder.errors.errorCode == "0000") {

	                    $('#totaltarget').text(reminder.data.totaltarget);
	                    $('#financialYear').text(reminder.data.financialYear);
	                    $('#totalTarget').text(reminder.data.totaltarget);
	                    $('#assignedTarget').text(reminder.data.assignedtarget);
	                    $('#unassignedTarget').text(reminder.data.unassignedtarget);

	                    // Set "My Target" for role "CH"
	                    var myTarget = reminder.data.targetdetails.find(function(targetDetail) {
	                        return targetDetail.role === "CH";
	                    });

	                    // If a "CH" role is found, display their target in "My Target"
	                    if (myTarget) {
	                        $('#myTarget').text(myTarget.target);
	                    } else {
	                        $('#myTarget').text("N/A"); // In case no "CH" role is found
	                    }
	                    
	                    // Clear the existing content in the zone targets container
	                    $('#zoneTargetsContainer').empty();
	                    let targetid = [];
	                    let empid = [];
	                    // Loop through targetdetails to display zone targets dynamically
	                    reminder.data.targetdetails.forEach(function(targetDetail) {
	                        if (targetDetail.zoneId && targetDetail.zoneName) { // Check for valid zoneId and zoneName
	                            // Dynamically append each zone's information
	                            
	                            $('#zoneTargetsContainer').append(
	                                '<div class="col-lg-4 col-md-4 col-sm-6">' +
	                                '<p>' + targetDetail.zoneName + '</p>' +
	                                '<h5><i class="fa fa-rupee"></i> ' + targetDetail.target + '</h5>' +
	                                '</div>'
	                            );
	                            targetid.push(targetDetail.zoneId);
	                            console.log(targetid);
	                        }
	                    });

	                 // Check if targetid is an array and not empty
	                    if (Array.isArray(targetid) && targetid.length > 0) {
	                        // Loop through targetid to show the details of the Zonal Head (ZH)
	                        targetid.forEach(zoneId => {
	                            reminder.data.targetdetails.forEach(targetDetail => {
	                                console.log('Processing targetDetail:', targetDetail); // Debugging step

	                                // Ensure the target detail matches the current zoneId and role is ZH
	                                if (targetDetail.zone == zoneId && targetDetail.role === "ZH") {
	                                    console.log('Found ZH for zoneId:', zoneId); // Debugging step
	                                    console.log('Found targetDetail.firstName:', targetDetail.firstName);
	                                    console.log('Found targetDetail.zone', targetDetail.zone);
	                                    
	                                    // Show ZH details
	                                    $('#zonelHeadContainer').append(
	                                    	    '<div class="col-lg-4 col-md-4 col-sm-6">' +
	                                    	        '<p>' + targetDetail.firstName + ' (' + targetDetail.role + ')</p>' +
	                                    	        '<h5><i class="fa fa-rupee"></i> ' + targetDetail.target + '</h5>' +
	                                    	    '</div>'
	                                    	);
	                                    empid.push(targetDetail.empId);
	                                    console.log(empid);

	                                }
	                            });
	                        });
	                    } else {
	                        console.error('targetid is not a valid array or is empty:', targetid); // Debugging step
	                    }
	                 
	                    if (Array.isArray(empid) && empid.length > 0) {
	                        // Loop through targetid to show the details of the Zonal Head (ZH)
	                        empid.forEach(empId => {
	                            reminder.data.targetdetails.forEach(targetDetail => {
	                                console.log('Processing targetDetail:', targetDetail); // Debugging step

	                                // Ensure the target detail matches the current zoneId and role is ZH
	                                if (targetDetail.managerId == empId) {
	                                    console.log('Found ZH for zoneId:', empId+"----"+targetDetail.managerId); // Debugging step
	                                    
	                                    // Show ZH details
	                                    $('#zonelHeadContainer').append(
	                                    	    '<div class="col-lg-4 col-md-4 col-sm-6">' +
	                                    	        '<p>' + targetDetail.firstName + ' (' + targetDetail.role + ')</p>' +
	                                    	        '<h5><i class="fa fa-rupee"></i> ' + targetDetail.target + '</h5>' +
	                                    	    '</div>'
	                                    	);

	                                }
	                            });
	                        });
	                    } else {
	                        console.error('targetid is not a valid array or is empty:', targetid); // Debugging step
	                    }
	                 
	                 


	                }
	            }
	        });
	    }
</script> -->


</html>