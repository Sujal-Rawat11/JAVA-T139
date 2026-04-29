package com.user.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.AppointmentDao;
import com.db.DBConnect;
import com.entity.Appointment;

@WebServlet("/appAppointment")
public class AppointmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String MOBILE_REGEX = "^[6-9][0-9]{9}$";
	private static final String GMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession();
		int userId = Integer.parseInt(req.getParameter("userid"));
		String fullname = req.getParameter("fullname");
		String gender = req.getParameter("gender");
		String age = req.getParameter("age");
		String appoint_date = req.getParameter("appoint_date");
		String email = req.getParameter("email");
		String phno = req.getParameter("phno");
		String diseases = req.getParameter("diseases");
		String doctorIdStr = req.getParameter("doct");
		String address = req.getParameter("address");

		if (email == null || !email.matches(GMAIL_REGEX)) {
			session.setAttribute("errorMsg", "Please enter a valid Gmail address");
			resp.sendRedirect("user_appointment.jsp");
			return;
		}
		if (phno == null || !phno.matches(MOBILE_REGEX)) {
			session.setAttribute("errorMsg", "Please enter a valid 10-digit Indian mobile number");
			resp.sendRedirect("user_appointment.jsp");
			return;
		}
		if (doctorIdStr == null || doctorIdStr.trim().isEmpty()) {
			session.setAttribute("errorMsg", "Please select a doctor");
			resp.sendRedirect("user_appointment.jsp");
			return;
		}
		int doctor_id = Integer.parseInt(doctorIdStr);

		Appointment ap = new Appointment(userId, fullname, gender, age, appoint_date, email, phno, diseases, doctor_id,
				address, "Pending");
		ap.setPrescription("");
		
		AppointmentDao dao = new AppointmentDao(DBConnect.getConn());
		
		if(dao.addAppointment(ap)) {
			session.setAttribute("sucMsg", "Appointment Successfully");
			resp.sendRedirect("user_appointment.jsp");
		} else {
			session.setAttribute("errorMsg", "Something wrong on server");
			resp.sendRedirect("user_appointment.jsp");
		}
		
	}

}
