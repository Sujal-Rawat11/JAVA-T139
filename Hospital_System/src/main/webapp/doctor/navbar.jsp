<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page isELIgnored="false"%>

<nav class="navbar navbar-expand-lg navbar-dark bg-success">
	<div class="container-fluid">
		<a class="navbar-brand" href="../index.jsp"><i
			class="fa-solid fa-hospital"></i> MEDI HOME</a>
		<button class="navbar-toggler" type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarSupportedContent"
			aria-controls="navbarSupportedContent" aria-expanded="false"
			aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarSupportedContent">
			<ul class="navbar-nav me-auto mb-2 mb-lg-0">

				<li class="nav-item">
					<c:choose>
						<c:when test="${sessionScope.userRole == 'DOCTOR'}">
							<a class="nav-link active" href="../index.jsp">HOME</a>
						</c:when>
						<c:when test="${sessionScope.userRole == 'ADMIN'}">
							<a class="nav-link active" href="../index.jsp">HOME</a>
						</c:when>
						<c:otherwise>
							<a class="nav-link active" href="../index.jsp">HOME</a>
						</c:otherwise>
					</c:choose>
				</li>
				<li class="nav-item"><a class="nav-link active"
					 href="patient.jsp">PATIENT</a></li>
			</ul>

			<form class="d-flex">
				<div class="dropdown">
					<button class="btn btn-light dropdown-toggle" type="button"
						id="dropdownMenuButton1" data-bs-toggle="dropdown"
						aria-expanded="false">
						<i class="fas fa-user-circle"></i> ${docObj.fullName}
					</button>
					<ul class="dropdown-menu" aria-labelledby="dropdownMenuButton1">
						<li><a class="dropdown-item" href="profile.jsp">Edit Profile</a></li>
						<li><a class="dropdown-item" href="../doctorLogout">Logout</a></li>
					</ul>
				</div>
			</form>

		</div>
	</div>
</nav>