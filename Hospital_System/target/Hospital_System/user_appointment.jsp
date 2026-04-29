<%@page import="com.db.DBConnect" %>
<%@page import="com.dao.DoctorDao" %>
<%@page import="com.dao.AppointmentDao" %>
<%
response.setHeader("Cache-Control", "no-cache");
response.setHeader("Cache-Control", "no-store");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page isELIgnored="false"%>
<%@ page import="com.entity.Doctor"%>
<%@ page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<! DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>User Appointment</title>
<%@include file="component/allcss.jsp"%>
<style type="text/css">
.paint-card {
	box-shadow: 0 0 10px 0 rgba(0, 0, 0, 0.3);
}

.backImg {
	height: 20vh;
	width: 100%;
	background-image: linear-gradient(rgba(0, 0, 0, 0.4), rgba(0, 0, 0, 0.4)),
		url(img/hos2.jpg);
	background-size: cover;
	background-repeat: no-repeat;
}
</style>
<script type="text/javascript">
function validateAppointmentForm() {
	var emailInput = document.querySelector('input[name="email"]');
	var phoneInput = document.querySelector('input[name="phno"]');
	var errorBox = document.getElementById("formValidationError");
	var mobileRegex = /^[6-9][0-9]{9}$/;
	var gmailRegex = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;

	errorBox.style.display = "none";
	errorBox.textContent = "";

	if (!gmailRegex.test(emailInput.value.trim())) {
		errorBox.textContent = "Please enter a valid Gmail address (example@gmail.com).";
		errorBox.style.display = "block";
		emailInput.focus();
		return false;
	}

	if (!mobileRegex.test(phoneInput.value.trim())) {
		errorBox.textContent = "Please enter a valid 10-digit Indian mobile number.";
		errorBox.style.display = "block";
		phoneInput.focus();
		return false;
	}

	return true;
}
</script>
</head>
<body>
	<%@include file="component/navbar.jsp"%>

	<div class="container-fluid backImg p-5">
		<p class="text-center fs-2 text-white"></p>
	</div>
	<div class="container p-3">
		<div class="row">
			<div class="col-md-6 p-5">
				<img alt="" src="img/doc44.jpg" width="400px">
			</div>

			<div class="col-md-6">
				<div class="card paint-card">
					<div class="card-body">
						<p class="fs-3 text-center">User Appointment</p>
						
						<c:if test="${not empty errorMsg}">

							<p class="text-center text-danger fs-4">${errorMsg}</p>
							<c:remove var="errorMsg" scope="session" />

						</c:if>
						
						<c:if test="${not empty sucMsg}">

							<p class="text-center text-success fs-4">${sucMsg}</p>
							<c:remove var="sucMsg" scope="session" />

						</c:if>


						<div id="formValidationError" class="alert alert-danger" style="display: none;"></div>
						<form class="row g-3" action="appAppointment" method="post" onsubmit="return validateAppointmentForm();">
							<input type="hidden" name="userid" value="${userObj.id}">

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">Full Name</label> <input
									required type="text" class="form-control" name="fullname">
							</div>

							<div class="col-md-6">
								<label>Gender</label><select class="form-control" name="gender"
									required>
									<option value="male">Male</option>
									<option value="female">Female</option>
								</select>
							</div>

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">age</label> <input
									required type="number" class="form-control" name="age">
							</div>

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">Appointment
									Date</label> <input required type="date" class="form-control"
									name="appoint_date">
							</div>

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">Email</label> <input
									required type="email" class="form-control" name="email"
									pattern="^[a-zA-Z0-9._%+-]+@gmail\.com$"
									title="Enter a valid Gmail address">
							</div>

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">Phone No</label> <input
									maxlength="10" minlength="10" required type="text" class="form-control"
									name="phno" pattern="^[6-9][0-9]{9}$"
									title="Enter a valid 10-digit Indian mobile number">
							</div>

							<div class="col-md-6">
								<label for="inputEmail4" class="form-label">Diseases</label> <input
									required type="text" class="form-control" name="diseases">
							</div>

							<div class="col-md-6">
								<label for="inputPassword4" class="form-label">Doctor</label> <select
									required class="form-control" name="doct">
									<option value="">--select--</option>
									<% 
									DoctorDao dao= new DoctorDao(DBConnect.getConn());
									List<Doctor> list = dao.getAllDoctor();
									for(Doctor d: list){
									%>	
									<option value="<%=d.getId()%>"><%=d.getFullName()%> (<%=d.getSpecialist() %>)
									</option>
									<%
									}
									%>
									
									

								</select>
							</div>

							<div class="col-md-12">
								<label>Full Address</label>
								<textarea required name="address" class="form-control" rows="3"
									cols=""></textarea>
							</div>
							
							<c:if test="${empty userObj}">
								<a href="user_login.jsp" class="col-md-6 offset-md-3 btn btn-success">Submit</a>
							</c:if>
							<c:if test="${not empty userObj}">
								<button class="col-md-6 offset-md-3 btn btn-success">Submit</button>
							</c:if>
													
						</form>


					</div>
				</div>
			</div>

		</div>
	</div>
	<%@include file="component/footer.jsp" %>
</body>

</html>