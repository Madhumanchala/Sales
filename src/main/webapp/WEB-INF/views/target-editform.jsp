
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>`
<!DOCTYPE html>

<html lang="en" >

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
 <div id="loader" style="display: none;" ><img src="img/loading.gif"> </div> 
 
  <!-- Layout wrapper -->
  <div class="layout-wrapper">
    <div class="layout-container">
      <!-- Layout container -->
      <div class="layout-page">
        <!-- Content wrapper -->
        <div class="content-wrapper">
          <!-- Content -->
          <div class="container-xxl flex-grow-1 container-p-y target">
            <div class="row">
            	<form id="targetDetailsForm" name="targetDetailsForm"
											method="post">
              <!-- Basic Layout -->
              <div class="col-xxl-12">
                <div class="card mb-4">
                  <div class="card-header d-flex align-items-center justify-content-between mb-0">
                    <h5 class="mb-0">Annual Country Target Edit</h5> 
					<div class="right-nav ">
                      <ul>
                        <li><a class="btn btn-secondary add-new btn-primary" href="#" onclick="submitTargetForm()" ><i
                              class="bx bx-arrow-back me-1"></i> Back </a> </li>
                      </ul>
                    </div>
                  </div>
                  <div class="card-body mt-4">
                    
                      <div class="row">
                       <div class="col-lg-3 col-md-4 col-sm-6">
                          <div class="form-group">
    		<label class="form-label" for="financialYear">Financial Year </label>
   		 <select class="form-control form-select select2" name="financialYear" id="financialYear">
    		  <option disabled selected> Select </option>
    		  <option  selected>${targetList.financialYear}</option>
   			 </select>
 			 </div>
                        </div>
                       <div class="col-lg-3 col-md-4 col-sm-6">
                          <div class="form-group">
    <label class="form-label" for="countryHead">Total Target</label>
    <div class="input-group">
      <span class="input-group-text"><i class="fa fa-rupee"></i></span>
      <input type="text" class="form-control" id="totalTarget" name="totalTargetValue" placeholder="Amount" value="${targetList.totaltarget}" 
      oninput="displayValueInWords(this)" />
    </div>
    <div id="valueInWords" class="valueWords"></div>
  </div>
                        </div>

						</div> 
                    
                  </div>
                </div>

              </div>
			  
			 <!-- Total Target-->
			  <div class="col-xxl-12">
                <div class="card mb-4">
                  <div class="card-header d-flex align-items-center justify-content-between mb-0">
                    <h5 class="mb-0">Total Target  <span class="bg-target" id="totalTargetValue" name="totalTargetValue" ><i class="fa fa-rupee"></i> ${targetList.totaltarget}</span> </h5>
                    
					<div class="d-flex totalAssigned"> <h5 class="mb-0">Assigned Target  <span class="bg-target"  id="assignedTargetValue"  name="assignedTargetValue" ><i class="fa fa-rupee"></i>  ${targetList.assignedtarget}</span> </h5> 
					<h5 class="mb-0">Unassigned Target   <span class="bg-target" name="unassignedTargetValue" id="unassignedTargetValue" ><i class="fa fa-rupee"></i> ${targetList.unassignedtarget}</span> </h5> </div>
                  </div>
                  <div class="card-body mt-4">
                  
                      <div class="row"> 
                      <c:forEach var="detail" items="${targetList.targetdetails}">
   						 <c:if test="${detail.role == 'CH'}">
                        <div class="col-lg-3 col-md-4 col-sm-6">
                          <div class="form-group">
                          <input type="hidden" id="otpId" name="countryHeadId"value="${detail.empId}">
                            <label class="form-label" for="myTarget">My Target </label>
                            <div class="input-group">
                              <span class="input-group-text"><i class="fa fa-rupee"></i></span>
                              <input type="text" class="form-control" name="countryHeadValue" id="countryHeadValue" placeholder="Amount" value="${detail.target}"
                              oninput="displayValueInWords(this)" />                              
                            </div>
                            <div id="valueInWords1" class="valueWords"></div>
                          </div>
                        </div>
                         </c:if>
				    </c:forEach>
					</div>
												<div class="row">
													<!-- Iterate through targetdetails list -->
													<c:forEach var="detail" items="${targetList.targetdetails}">
														<c:if
															test="${detail.zoneId != 0 && detail.zoneName != ''}">
															<div class="col-lg-3 col-md-4 col-sm-6">
																<div class="form-group">
																<input type="hidden" id="zonesId" name="ZoneTargetId"
																	value="${detail.zoneId}">
																	<label class="form-label" for="zoneTarget">${detail.zoneName}</label>
																	<div class="input-group">
																		<span class="input-group-text"><i
																			class="fa fa-rupee"></i></span> <input type="text"
																			class="form-control" 	id="ZoneTargetValue_${detail.zoneId}"  name="ZoneTargetValue"
																			placeholder="Amount" value="${detail.target}"  oninput="displayValueInWords(this)" />
																	</div>
																	<div id="valueInWords2_${detail.zoneId}"
																	class="valueWords"></div>
																</div>
															</div>
														</c:if>
													</c:forEach>
												</div>
                    
                  </div>
                </div>
              </div>
			  
			<%--  <p>${targetList}</p> --%>
			   <!-- Total Target-->
			  <div class="col-xxl-12">
  <!-- Accordion --> 
  <div class="row">
    <div class="col-md mb-4 mb-md-0"> 
     <!-- Zone Details Accordion -->
<div class="accordion" id="accordionExample">
  <c:forEach var="targetDetail" items="${targetList.targetdetails}">
    <c:if test="${not empty targetDetail.zoneId && not empty targetDetail.zoneName}">
      <div class="card accordion-item">
        <h2 class="accordion-header" id="heading${targetDetail.zoneId}">
          <button type="button" class="accordion-button collapsed" data-bs-toggle="collapse" data-bs-target="#accordion${targetDetail.zoneId}" aria-expanded="false" aria-controls="accordion${targetDetail.zoneId}">
            ${targetDetail.zoneName} <span class="bg-target" id="remainingTarget_${targetDetail.zoneId}"  ><i class="fa fa-rupee"></i> ${targetDetail.target}</span>
          </button>
        </h2>
        <div id="accordion${targetDetail.zoneId}" class="accordion-collapse collapse" data-bs-parent="#accordionExample">
          <div class="accordion-body">
            <!-- Zonal Head Details -->
			
			  <c:forEach var="zonalheadDetail" items="${targetList.targetdetails}">
            <c:if test="${targetDetail.zoneId == zonalheadDetail.zone && zonalheadDetail.role == 'ZH'}">
              <div class="row">
                <div class="col-lg-3 col-md-4 col-sm-6">
                  <div class="form-group">
                    <input type="hidden" name="zonalHeadId_${targetDetail.zoneId}" value="${zonalheadDetail.empId}">
                    <label class="form-label">${zonalheadDetail.firstName} ${zonalheadDetail.lastName} (ZH)</label>
                    <div class="input-group">
                      <span class="input-group-text"><i class="fa fa-rupee"></i></span>
                      <input type="text" class="form-control" id="zonalHeadValue_${targetDetail.zoneId}" name="zonalHeadValue_${zonalheadDetail.zone}" placeholder="Amount" value="${zonalheadDetail.target}"
                      	oninput="displayValueInWords(this)" >
                    </div>
                    <div id="valueInWordsZonalHead_${targetDetail.zoneId}"class="valueWords"></div>
                  </div>
                </div>
              </div>
            </c:if>
			</c:forEach>

            <!-- BDE Details -->
            <div class="row">
            <c:forEach var="bdeDetail" items="${targetList.targetdetails}">
              <c:if test="${targetDetail.zoneId == bdeDetail.zone && bdeDetail.role == 'BDE'}">
              
                
                  <div class="col-lg-3 col-md-4 col-sm-6">
                    <div class="form-group">
                      <input type="hidden" name="bdeId_${targetDetail.zoneId}" value="${bdeDetail.empId}">
                      <label class="form-label">${bdeDetail.firstName} ${bdeDetail.lastName} (BDE)</label>
                      <div class="input-group">
                        <span class="input-group-text"><i class="fa fa-rupee"></i></span>
                        <input type="text" class="form-control" name="bdeValue_${targetDetail.zoneId}_${bdeDetail.empId}"
                        id="bdeValue_${targetDetail.zoneId}_${bdeDetail.empId}"
                         placeholder="Amount" value="${bdeDetail.target}"
                        	oninput="displayValueInWords(this)" >
                      </div>
                      <div id="valueInWordsBDE_${targetDetail.zoneId}_${bdeDetail.empId}"  class="valueWords"></div>
                    </div>
                  </div>
     
              </c:if>
            </c:forEach>
            </div>
                
          </div>
        </div>
      </div>
    </c:if>
  </c:forEach>
</div>
    </div>
  </div> 
 <!--  <button type="button" onclick="saveTargetDetails()" class="btn btn-primary">Submit</button> -->
   <button type="submit" class="btn btn-primary mt-4 float-end">Submit</button> 
</div>
			  	</form>
              <!-- Basic with Icons -->
            </div>
            
          </div>
          <!-- / Content -->

          <!-- Footer -->
         	<%@include file="footer.jsp"%>
          <!-- / Footer -->
        </div>
        <!-- Content wrapper -->
      </div>
      <!-- / Layout page -->
    </div>

  </div>
  <!-- / Layout wrapper -->
</body>

<!-- Notification Modal -->
	<div class="modal fade" id="targetFormModelEdit" tabindex="-6"
		aria-labelledby="notificationModalLabel" aria-hidden="true">
		<div class="modal-dialog" style="max-width: 320px;">
			<div class="modal-content text-center">
			<!-- 	<div class="modal-header justify-content-center">
					<h5 class="modal-title" id="notificationModalLabel">Notification</h5>
				</div> -->
				<div class="modal-body">
					<p id="targetEditMessage3"></p>
				</div>
				<div class="modal-footer justify-content-center">
					<button class="btn btn-primary"
						onClick="window.location.href='/sales/targetList';">OK</button>
				</div>
			</div>
		</div>
	</div>


<script type="text/javascript">
		
	
$(document).ready(function () {
    $('#targetList').dataTable({
       order: [[0, 'desc']]
     });    
	 });
	
	$(document).on('click', '.edit', function (e) {
		e.stopPropagation(); // Prevent the row click event
		var clientId = $(this).data('id');
		editLead(clientId);
	});

	function editLead(id) {
		window.location.href = 'editClient?id=' + id;
	}
	

</script>
<script>
   $(document).ready(function(){
       $(".active").removeClass("active");
       $("#targetnavid").addClass("active");
    });
   
   function submitTargetForm() {
	    // Create a form dynamically and submit it as a POST request
	    var form = document.createElement('form');
	    form.method = 'POST';
	    form.action = 'targetList';  // Ensure this matches the URL in your @PostMapping

	    document.body.appendChild(form);
	    form.submit();  // Submit the form
	}
   
  </script>
  
  
  <script type="text/javascript">
    function saveTargetDetails() {
    	
        var formData = $("#targetDetailsForm").serializeArray();
        var formObject = {};

        formData.forEach(function (field) {
            if (formObject[field.name]) {
                if (!Array.isArray(formObject[field.name])) {
                    formObject[field.name] = [formObject[field.name]];
                }
                formObject[field.name].push(field.value);
            } else {
                formObject[field.name] = field.value;
            }
        }); 
        
        // Add assigned, unassigned, and total target values to the formObject
        var assignedTargetValue = $('#assignedTargetValue').text().trim().replace(/\₹|\s/g, '');
        var unassignedTargetValue = $('#unassignedTargetValue').text().trim().replace(/\₹|\s/g, '');
        var totalTargetValue = $('#totalTargetValue').text().trim().replace(/\₹|\s/g, '');

        formObject['assignedtarget'] = assignedTargetValue;
        formObject['unassignedtarget'] = unassignedTargetValue;
        formObject['totaltarget'] = totalTargetValue;
        
        console.log("Hari");  
        console.log(formObject);

       $.ajax({
            url: "saveTarget",
            type: "POST",
            dataType: "json",
            contentType: "application/json; charset=utf-8",
            data: JSON.stringify(formObject),
            
            
            success: function (result) {
                console.log(result); // Log the response from the backend
                showNotificationModal('Target Details Saved Successfully');
            },
            error: function (error) {
                console.log(error); // Log any error
                var errorMessage = error.responseText ? error.responseText : "Failed to Update Target Detailsmad";
                showNotificationModal(errorMessage); // Show the error message from the backend
            }
        });
            
           /*  success: function (result) {
			console.log(result);
  	        showNotificationModal('Target Details Updated Successfully');
            },
            error: function (error) {
			console.log(error);
            showNotificationModal('Failed to Update Target Details'); */
      //  });
    }

    $(document).ready(function () {
        $("#targetDetailsForm").on("submit", function (event) {
            event.preventDefault();
            saveTargetDetails();
        });
    });
    
    function showNotificationModal(message) {
	    $('#targetEditMessage3').text(message);
	    $('#targetFormModelEdit').modal('show');
	}
</script>

<script>
	 $(document).ready(function() {
		    function updateTargetValues() {
		        var totalTarget = parseFloat($('#totalTarget').val()) || 0;
		        var countryHeadTarget = parseFloat($('#countryHeadValue').val()) || 0;
		        var zoneTargetsTotal = 0;
		        
		        // Sum up all zone targets
		        $('input[name="ZoneTargetValue"]').each(function() {
		            var zoneTargetValue = parseFloat($(this).val()) || 0;
		            zoneTargetsTotal += zoneTargetValue;
		        });

		        // Calculate assigned and unassigned targets
		        var assignedTarget = countryHeadTarget + zoneTargetsTotal;
		        var unassignedTarget = totalTarget - assignedTarget;

		        // Update the display
		        $('#totalTargetValue').text(totalTarget.toFixed(2));
		        $('#assignedTargetValue').text(assignedTarget.toFixed(2));
		        $('#unassignedTargetValue').text(unassignedTarget.toFixed(2));

		        // Update colors based on the remaining targets
		        $('#remainingTotalTarget').text(unassignedTarget.toFixed(2)).css('color', unassignedTarget <= 0 ? 'green' : 'red');
		    }

		    // Event listeners for inputs
		    $('#totalTarget').on('input', updateTargetValues);
		    $('#countryHeadValue').on('input', updateTargetValues);
		    $(document).on('input', 'input[name="ZoneTargetValue"]', updateTargetValues);

		    // Initial update on page load
		    updateTargetValues();
		});
	 

	 document.addEventListener('DOMContentLoaded', function() {
	     // Get all input elements dynamically
	     var inputs = document.querySelectorAll('input[name="ZoneTargetValue"]');

	     // Add event listeners to each input
	     inputs.forEach(function(input) {
	         input.addEventListener('input', function() {
	             // Extract zoneId from the input's ID
	             var zoneId = input.id.split('_')[1];
	             var currentValue = parseFloat(input.value) || 0; // Parse input value as float

	             // Call function to update color and span content
	             updateRemainingTargetColor(zoneId, currentValue);

	             // Update the associated span with the current value
	             var spanId = 'remainingTarget_' + zoneId; // Assuming span ID format
	             var spanElement = document.getElementById(spanId);
	             if (spanElement) {
	                 spanElement.textContent = currentValue.toFixed(2); // Example: Update span content
	             }
	         });
	     });
	 });

	 function updateRemainingTargetColor(zoneId, value) {
	     // Your function to update color based on value
	     // Example:
	     var spanId = 'remainingTarget_' + zoneId;
	     var spanElement = document.getElementById(spanId);
	    /*  if (spanElement) {
	         // Example logic to update color based on value
	         if (value === 0) {
	             spanElement.style.color = 'green';
	         } else {
	             spanElement.style.color = 'blue';
	         }
	     } */
	 }
	 
	 
    </script>
    

	<script>
		function numberToWordsIndianCurrency(number) {
		    const ones = ["", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"];
		    const teens = ["Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"];
		    const tens = ["", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"];
		    const scales = ["", "Thousand", "Lakh", "Crore"]; // Indian scales

		    if (number === 0) return "Zero Rupees";

		    let words = "";

		    function getHundreds(num) {
		        let result = "";
		        if (num > 99) {
		            result += ones[Math.floor(num / 100)] + " Hundred ";
		            num %= 100;
		        }
		        if (num > 19) {
		            result += tens[Math.floor(num / 10)] + " ";
		            num %= 10;
		        } else if (num >= 10) {
		            result += teens[num - 10] + " ";
		            return result;
		        }
		        result += ones[num] + " ";
		        return result;
		    }

		    // Process the number in Indian scales: Crore, Lakh, Thousand, Hundred, etc.
		    if (number >= 10000000000) { // For Lakh Crores
		        let lakhCrorePart = Math.floor(number / 10000000000);
		        words += getHundreds(lakhCrorePart) + "Lakh Crore ";
		        number %= 10000000000;
		    }
		    if (number >= 10000000) { // For Crores
		        let crorePart = Math.floor(number / 10000000);
		        words += getHundreds(crorePart) + "Crore ";
		        number %= 10000000;
		    }
		    if (number >= 100000) { // For Lakhs
		        let lakhPart = Math.floor(number / 100000);
		        words += getHundreds(lakhPart) + "Lakh ";
		        number %= 100000;
		    }
		    if (number >= 1000) { // For Thousands
		        let thousandPart = Math.floor(number / 1000);
		        words += getHundreds(thousandPart) + "Thousand ";
		        number %= 1000;
		    }
		    if (number > 0) { // For Hundreds and below
		        words += getHundreds(number);
		    }

		    return words.trim() + " 	Rupees"; // Append "Rupees" at the end
		}

		// Example usage:
		console.log(numberToWordsIndianCurrency(2000000000000)); // "Two Lakh Crore Rupees"
		console.log(numberToWordsIndianCurrency(200000000000)); // "Twenty Thousand Crore Rupees"
		console.log(numberToWordsIndianCurrency(20000000000)); // "Two Thousand Crore Rupees"
		console.log(numberToWordsIndianCurrency(2000000000));  // "Two Hundred Crore Rupees"
		console.log(numberToWordsIndianCurrency(2000000));     // "Twenty Lakh Rupees"
		console.log(numberToWordsIndianCurrency(123456));      // "One Lakh Twenty Three Thousand Four Hundred Fifty Six Rupees"

  function displayValueInWords(inputElement) {
	    const value = parseInt(inputElement.value);
	    const words = value ? numberToWordsIndianCurrency(value) : '';

	    // Dynamically find the corresponding div element based on the input field's id
	    const targetId = inputElement.id;

	    if (targetId.startsWith('totalTarget')) {
	        document.getElementById('valueInWords').textContent = words + " only" ;
	    } else if (targetId.startsWith('countryHeadValue')) {
	        document.getElementById('valueInWords1').textContent = words+ " only";
	    } else if (targetId.startsWith('ZoneTargetValue')) {
	        // For the zones, assuming the id is of the form ZoneTargetValue_<id>
	        const zoneId = targetId.split('_')[1];
	        document.getElementById('valueInWords2_' + zoneId).textContent = words + " only";
	    } else if (targetId.startsWith('zonalHeadValue')) {
	        // For the zonal head, assuming the id is of the form zonalHeadValue_<zone.id>
	        const zoneId = targetId.split('_')[1];
	        document.getElementById('valueInWordsZonalHead_' + zoneId).textContent = words + " only";
	    } else if (targetId.startsWith('bdeValue')) {
	        // For the BDE, assuming the id is of the form bdeValue_<zone.id>_<item.id>
	        const [zoneId, empId] = targetId.split('_').slice(1);
	        document.getElementById('valueInWordsBDE_' + zoneId + '_' + empId).textContent = words + " only";
	    }
	}
  
</script>


</html>