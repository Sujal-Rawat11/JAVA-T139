<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Comment</title>
<%@include file="../component/allcss.jsp"%>
</head>
<body>
	<c:if test="${empty docObj }">
		<c:redirect url="../doctor_login.jsp"></c:redirect>
	</c:if>

	<%@include file="navbar.jsp"%>

	<div class="container p-4">
		<div class="row">
			<div class="col-md-6 offset-md-3">
				<div class="card">
					<div class="card-body">
						<p class="fs-4 text-center">Update Appointment</p>
						<form action="../updateStatus" method="post">
							<div class="mb-3">
								<label>Appointment ID</label>
								<input type="text" name="id" class="form-control" value="<%=request.getParameter("id")%>" readonly>
							</div>
							<div class="mb-3">
								<label>Appointment Status</label>
								<select name="status" class="form-control" required>
									<option value="">--Select Status--</option>
									<option value="Accepted">Accepted</option>
									<option value="Rejected">Rejected</option>
								</select>
							</div>
							<div class="mb-3">
								<label>Prescription</label>
								<textarea name="prescription" class="form-control" rows="4"
									placeholder="Write prescription for this patient"></textarea>
							</div>
							<div class="text-center">
								<button class="btn btn-success">Submit</button>
								<a href="patient.jsp" class="btn btn-secondary">Back</a>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
</body>
</html>
