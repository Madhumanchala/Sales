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
										<h5 class="mb-0">Edit Lead</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="#" onclick="submitLeadListForm()" ><i class="bx bx-arrow-back me-1"></i>
														Back </a></li>
											</ul>
										</div>
									</div>
									<div class="card-body mt-4">
										<form action="edit-Lead"
											onSubmit="return validateLeadDetails()" method="post" enctype="multipart/form-data" >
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
														<input type="hidden" id="id" name="id"
															value="${LeadDetails.id}"> <label
															class="form-label" for="budget">Budget </label> 
															<input
															type="text" value="${LeadDetails.budget}"
															class="form-control" id="budget" name="budget"
															placeholder="Enter Budget" disabled="disabled" />
													</div>
												</div>

												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="client">Project-Type </label> 
														 <select
															class="form-control form-select select2 clientDropDown"
															id="projectType" name="projectType" disabled="disabled">
															<option disabled selected>Select</option>

															<c:forEach items="${projectList}" var="p">
																<option value='${p.id}' ${p.id eq LeadDetails.projectType? "selected":""}>${p.projecttype }</option>
															</c:forEach>
														</select>
													</div>
												</div>

												<div class="col-lg-12 col-md-12 col-sm-12">
													<div class="form-group">
														<label class="form-label" for="description">Description
														</label>
														<textarea id="description" name="description"
															maxlength="50" class="form-control" disabled="disabled"> ${LeadDetails.description}</textarea>
													</div>
												</div>

												<div class="col-lg-6 col-md-6 col-sm-6">
													<div class="form-group">
														<label class="form-label" for="status">Status </label> <select
															class="select2" id="status"
															name="leadtracker.status">

															<option disabled>Select</option>
															<c:forEach var="option" items="${leadstatusList}">
																<option value="${option.id}"
																	${option.id == LeadDetails.status ? 'selected' : ''}>${option.statusName}</option>
															</c:forEach>
														</select>

													</div>
												</div>

												<!-- <div class="col-md-4 chooseFileSec" id="uploadFileSection"
													style="display: none;">
													<input type="file" class="form-control chooseFile"
														name="leadtracker.file" id="proposalFiles"
														accept="application/pdf">
													<p class="DragDrop">
														<img src="resources/images/uploadcloud.png" alt=""
															width="30px"> Drag and Drop here or Browse file
													</p>
													<p class="red"
														style="font-size: 13px; text-align: right; margin-top: -11px;">Max
														file size 1MB</p>
													<span id="proposalFileList"
														style="float: right; margin-top: -5px;"></span>
												</div> -->

												<!-- File upload field -->
											
												 <div class="col-lg-6 col-md-6 col-sm-6">
												 	<div id="uploadFileSection"
													style="display: none;">
													<div class="form-group">
														<label class="form-label" for="file">Upload File</label> <input
															type="file" class="form-control" id="file"
															name="file" />
													</div>
												</div> 
												<!-- <div id="wonfield"
													style="display: none;">
												
													<div class="form-group">
														<label class="form-label" for="budget">Won Budget </label> <input
															type="text" class="form-control" id="Wonbudget" onkeyup="removewaring()"
															name="budget" placeholder="Enter Budget" />
															<span id="budget-span"></span>
															
													</div>
												</div> -->
												</div>
												
																								
												<!-- <div class="form-group">
													<label for="resume_doc" class="form-label required">Upload
														your resume here.</label> <input type="file" name="leadtracker.file"
														id="leadtracker.file" class="form-control"
														accept=".pdf,.doc,.docx"> <span
														style="font-size: 12px; color: blue">(Only pdf, doc
														and docx type are allowed)</span><br> <span
														class="resume_error errorfield" style="color: red"></span>
												</div> -->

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

												<div class="col-lg-12 col-md-12 col-sm-12">
													<h4>Reminder</h4>
												</div>

												<div class="col-lg-12 col-md-12 col-sm-12">
													<div class="form-group form-check">
														<input type="checkbox" class="form-check-input"
															id="remainderCheckbox" onchange="toggleRemainderFields()">
														<label class="form-check-label" for="remainderCheckbox">Add
															Reminder</label>
													</div>
												</div>

												<div id="remainderFields" style="display: none;">
													
													<div class="col-lg-6 col-md-6 col-sm-6">
														<div class="form-group">
															<label class="form-label" for="remainderDate1">Reminder
																Date Time </label> <input type="text"
																value="${LeadDetails.reminder.remainderDate}"
																class="form-control"
																id="remainderDate1" name="reminder.remainderDate"
																placeholder="Enter Reminder" />
														</div>
													</div>
													

													<div class="col-lg-6 col-md-6 col-sm-6">
														<div class="form-group">
															<label class="form-label" for="Remark">Remark</label>
															<textarea id="Remark" name="reminder.remark"
																maxlength="200" class="form-control">${LeadDetails.reminder.remark}</textarea>
														</div>
													</div>


												</div>
											</div>
											<!-- <div class="text-end"> -->
											<button type="submit" class="btn btn-primary">Update</button>

											<hr>

											<div class="col-lg-12 col-md-12 col-sm-12">
												<h5>Lead Tracker</h5>
											</div>

											<div class="table-responsive1">
												<table class="table " id="leadList">
													<thead>
														<tr>
															<th>Date Time</th>
															<th>Status</th>
															<th>Remark</th>
															<th>FileName</th>
														 	<th>FILE</th> 

														</tr>
													</thead>
													<tbody>
														<c:forEach items="${leadTrackHistory}" var="lead">
															<tr onclick="editLead(${lead.id})">
																<td>${lead.leadupdatedts}</td>
																<td>${lead.status}</td>
																<td>${lead.leadRemark}</td>
																<td>${lead.filename}</td>
															    <td> 			
			          											 <%--  <a href="data:application/pdf;base64,${lead.image}" 	
			          											  value="${lead.filename}" 
			          											  onclick='viewImage()' > ${lead.filename}</a> --%>
																	<a href="#" onclick="viewImage('${lead.image}')">${lead.filename}</a>



																</td> 
															  	
															  	
															</tr>
														</c:forEach>
													</tbody>
												</table>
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
<!-- 	<script src="js/menu.js"></script> -->
	<script src="js/select2.js"></script>
	<script src="js/moment.min.js"></script>
	<script src="js/bootstrap-datetimepicker.min.js"></script> -->

	<script src="js/main.js"></script>

<script type="text/javascript">


function submitLeadListForm() {
    // Create a form dynamically to submit the POST request
    var form = document.createElement('form');
    form.method = 'POST';
    form.action = 'leadList';  // The URL where the POST request should go

    document.body.appendChild(form); // Add the form to the document body
    form.submit();  // Submit the form to trigger the POST request
}

    $(document).ready(function () {
        // On change of status dropdown
        $('#status').on('change', function () {
            var selectedStatus = $(this).val();

            // Check if the selected status is "Proposal Submitted" (ID = 3)
            if (selectedStatus == '3') {  // Replace '3' with the actual ID of "Proposal Submitted"
                $('#uploadFileSection').show();
                $('#wonfield').hide(); // Show the file upload section
            } else if(selectedStatus == '4') {
            	 $('#wonfield').show(); 	
                 $('#uploadFileSection').hide();  // Ensure uploadFileSection is hidden

            }
            else {
                $('#uploadFileSection').hide();
                $('#wonfield').hide(); // Hide the file upload section
            }
        });

        // Trigger the change event on page load in case the status is pre-selected
        $('#status').trigger('change');
    });
</script>


	<script>
		function toggleRemainderFields() {
			var remainderFields = document.getElementById("remainderFields");
			var checkbox = document.getElementById("remainderCheckbox");
			remainderFields.style.display = checkbox.checked ? "block" : "none";
		}
	</script>

	<script type="text/javascript">
		$(function() {
			$('#remainderDate1').datetimepicker({
				defaultDate : new Date(),
				format : 'DD/MM/YYYY HH:mm',
				minDate: new Date() 
			});
		});
	</script>
	<script type="text/javascript">
		$(function() {
			$('#timeline').datetimepicker({
				defaultDate : new Date(),
				format : 'DD/MM/YYYY',
				minDate: new Date() 
			});
		});
	</script>

<script type="text/javascript">
$('document').ready(function(){
// 	console.log(":::",${LeadDetails});
	
});

//function viewImage() {

//	var dataUrl = event.target.href;
	//var newTab = window.open();
	/* newTab.document.write('<html><body><img src="' + dataUrl + '"></body></html>'); */
	//newTab.document
	//.write('<object target="_blank" data="' + dataUrl + '" type="application/pdf" width="100%" height="100%"> <img src="' + dataUrl + '"  alt="Example Image" width="100%" height="100%"></object>');
	//	.write('<object data="' + dataUrl + '" type="application/pdf " width="1500 " height="800 "> <img src="' + dataUrl + '" alt="Example Image " width="1500 " height="800 "></object>');

//}

function viewImage(base64Data) {
    const byteCharacters = atob(base64Data);
    const byteArrays = [];

    for (let i = 0; i < byteCharacters.length; i += 1024) {
        const slice = byteCharacters.slice(i, i + 1024);
        const byteNumbers = new Array(slice.length);

        for (let j = 0; j < slice.length; j++) {
            byteNumbers[j] = slice.charCodeAt(j);
        }

        const byteArray = new Uint8Array(byteNumbers);
        byteArrays.push(byteArray);
    }

    const blob = new Blob(byteArrays, { type: 'application/pdf' });
    const blobUrl = URL.createObjectURL(blob);
    window.open(blobUrl, '_blank');
}


$(document).ready(function() {
	$('.select2').select2();
});
</script>

</body>

</html>