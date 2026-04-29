package com.doctor.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.AppointmentDao;
import com.db.DBConnect;
import com.entity.Doctor;

@WebServlet("/updateStatus")
public class UpdateStatus extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Doctor d = (Doctor) session.getAttribute("docObj");
		if (d == null) {
			resp.sendRedirect("doctor_login.jsp");
			return;
		}

		try {
			int id = Integer.parseInt(req.getParameter("id"));
			String status = req.getParameter("status");
			if (!"Accepted".equals(status) && !"Rejected".equals(status)) {
				session.setAttribute("errorMsg", "Invalid status");
				resp.sendRedirect("doctor/patient.jsp");
				return;
			}
			AppointmentDao dao = new AppointmentDao(DBConnect.getConn());
			if (dao.updateStatus(id, d.getId(), status)) {
				session.setAttribute("sucMsg", "Appointment status updated");
			} else {
				session.setAttribute("errorMsg", "Unable to update appointment status");
			}
		} catch (Exception e) {
			session.setAttribute("errorMsg", "Invalid request");
		}
		resp.sendRedirect("doctor/patient.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Doctor d = (Doctor) session.getAttribute("docObj");

		if (d == null) {
			resp.sendRedirect("doctor_login.jsp");
			return;
		}

		try {
			int id = Integer.parseInt(req.getParameter("id"));
			String status = req.getParameter("status");
			String prescription = req.getParameter("prescription");
			if (prescription == null) {
				prescription = "";
			} else {
				prescription = prescription.trim();
			}

			if (!"Accepted".equals(status) && !"Rejected".equals(status)) {
				session.setAttribute("errorMsg", "Please select a valid appointment status");
				resp.sendRedirect("doctor/comment.jsp?id=" + id);
				return;
			}

			AppointmentDao dao = new AppointmentDao(DBConnect.getConn());
			if (dao.updateStatusAndPrescription(id, d.getId(), status, prescription)) {
				session.setAttribute("sucMsg", "Appointment updated successfully");
			} else {
				session.setAttribute("errorMsg", "Unable to update appointment");
			}
		} catch (Exception e) {
			session.setAttribute("errorMsg", "Invalid request");
		}

		resp.sendRedirect("doctor/patient.jsp");
	}
}
