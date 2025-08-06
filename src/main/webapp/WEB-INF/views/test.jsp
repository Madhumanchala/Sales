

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
									<div class="card-header d-flex align-items-center justify-content-between mb-0">
										<h5 class="mb-0">Lead List</h5>
										<div class="right-nav ">
											<ul>
												<li><a class="btn btn-secondary add-new btn-primary"
													href="createLeads"> <i class="bx bx-plus me-1"></i>
														Add Lead
												</a></li>
											</ul>
										</div>
									</div>
									<%-- <p>${leads.}</p> --%>
									<div class="table-responsive1">
										<div id="no-more-tables">
											<table id="leadList" class="table tablelist leadList" style="width: 100%;">
												<thead>
													<tr>
													<th>Lead Name</th>
														<th>Client Name</th>
														<th>Project type</th>
<!-- 														<th>Transaction Type</th> -->
														<th>Budget</th>
														<th>Time Line</th>
														
														<th width="15%">Status</th>
														<th>Action</th>
													</tr>
												</thead>
												<tbody>
													<c:forEach items="${leads}" var="lead">
														<tr style="cursor: pointer;">
														<td data-title="Lead Name">${lead.leadName}</td>
														<td data-title="Client Name">${lead.clientName}</td>
															<td data-title="Project type">${lead.projectType}</td>
															<td data-title="Budget">${lead.budget}</td>
<%-- 															<td data-title="Description">${lead.description}</td> --%>
															<td data-title="timeline">${lead.timeline}</td>
													
															<td data-title="Status"><span class="status ${fn:toLowerCase(fn:replace(lead.status,' ', ''))}"> ${lead.status}</span></td>
															<td data-title="Action">
																<span class="edit" data-bs-toggle="modal" data-bs-target="#editmodal" data-id="${lead.id}">
																	<a href="#" data-bs-toggle="tooltip" data-bs-placement="top" title="Edit"> <i class="bx bx-edit-alt me-1"></i>  </a>
																</span>
															<%-- 	<span class="add" data-bs-toggle="modal" data-bs-target="#addClientManagermodal" data-id="${lead.id}">
																	<a href="#" data-bs-toggle="tooltip" data-bs-placement="top" title="Add-Reminder"> <i class="bx bx-plus-circle"></i> </a>
																</span> --%>
																<span class="edits"
															data-bs-toggle="modal" data-bs-target="#editRemindermodalLabel"
															data-id="${lead.id}"> <a href="#"
																data-bs-toggle="tooltip" data-bs-placement="top"
																title="Edits"> <i class="bx bx-edit me-1"></i> </i>
															</a>
														</span>
															
															</td>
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

					<%@include file="footer.jsp"%>
					<div class="content-backdrop fade"></div>
				</div>
			</div>
		</div>
		<div class="layout-overlay layout-menu-toggle"></div>
	</div>

	
	<script>
		$(document).ready(function () {
			$('#leadList').dataTable();
		});

		$(function () {
			$('#remainderDate').datetimepicker();
		});

	

</script>


</body>
</html>

