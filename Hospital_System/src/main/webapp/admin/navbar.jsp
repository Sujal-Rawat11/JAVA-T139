<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false"%>
<%
String role = (String) session.getAttribute("userRole");
%>

<nav class="navbar navbar-expand-lg navbar-dark bg-success">
  <div class="container-fluid">
    <a class="navbar-brand" href="<%=request.getContextPath()%>/index.jsp"><i class="fa-solid fa-hospital"></i> MEDI HOME</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarSupportedContent">
      <ul class="navbar-nav me-auto mb-2 mb-lg-0">

        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="<%=request.getContextPath()%>/index.jsp">HOME</a>
        </li>
        <%
        if ("admin".equals(role)) {
        %>
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="<%=request.getContextPath()%>/admin/doctor.jsp">ADD DOCTOR</a>
        </li>
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="<%=request.getContextPath()%>/admin/view_doctor.jsp">VIEW DOCTOR</a>
        </li>
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="<%=request.getContextPath()%>/doctor/patient.jsp">PATIENT</a>
        </li>
        <%
        }
        %>     
      </ul>
      
      <form class="d-flex">
		<div class="dropdown">
		  <button class="btn btn-light dropdown-toggle" type="button" 
		  id="dropdownMenuButton1" data-bs-toggle="dropdown"
		   aria-expanded="false">Admin</button>
		  <ul class="dropdown-menu" aria-labelledby="dropdownMenuButton1">
		    <li><a class="dropdown-item" href="<%=request.getContextPath()%>/adminLogout">Logout</a></li>
		  </ul>
		</div>
	</form>
      
    </div>
  </div>
</nav>