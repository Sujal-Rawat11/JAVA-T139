package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entity.Appointment;

public class AppointmentDao {
	private Connection conn;

	public AppointmentDao(Connection conn) {
		super();
		this.conn = conn;
	}
	
	public boolean addAppointment(Appointment ap) {
			boolean f=false;
			
			try {
				
				String sqlWithPrescription = "insert into appointment(user_id,fullname,gender,age,appoint_date,email,phno,diseases,doctor_id,address,status,prescription) values(?,?,?,?,?,?,?,?,?,?,?,?)";
				PreparedStatement ps = conn.prepareStatement(sqlWithPrescription);
				ps.setInt(1, ap.getUserId());
				ps.setString(2, ap.getFullName());
				ps.setString(3, ap.getGender());
				ps.setString(4, ap.getAge());
				ps.setString(5, ap.getAppoinDate());
				ps.setString(6, ap.getEmail());
				ps.setString(7, ap.getPhNo());
				ps.setString(8, ap.getDiseases());
				ps.setInt(9, ap.getDoctorId());
				ps.setString(10, ap.getAddress());
				ps.setString(11, ap.getStatus());
				ps.setString(12, ap.getPrescription());

				int i = ps.executeUpdate();
				if (i == 1) {
					f = true;
				}
			} catch (SQLException se) {
				// Backward compatibility for DBs where prescription column is not added yet.
				try {
					String sqlWithoutPrescription = "insert into appointment(user_id,fullname,gender,age,appoint_date,email,phno,diseases,doctor_id,address,status) values(?,?,?,?,?,?,?,?,?,?,?)";
					PreparedStatement ps = conn.prepareStatement(sqlWithoutPrescription);
					ps.setInt(1, ap.getUserId());
					ps.setString(2, ap.getFullName());
					ps.setString(3, ap.getGender());
					ps.setString(4, ap.getAge());
					ps.setString(5, ap.getAppoinDate());
					ps.setString(6, ap.getEmail());
					ps.setString(7, ap.getPhNo());
					ps.setString(8, ap.getDiseases());
					ps.setInt(9, ap.getDoctorId());
					ps.setString(10, ap.getAddress());
					ps.setString(11, ap.getStatus());
					int i = ps.executeUpdate();
					if (i == 1) {
						f = true;
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			return f;
	}
	
	public List<Appointment> getAllAppointmentByLoginUser(int userId){
		List<Appointment> list = new ArrayList<Appointment>();	
		Appointment ap = null;
		
		try {
			
			String sql="select * from appointment where user_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1,userId);
			
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				ap=new Appointment();
				ap.setId(rs.getInt("id"));
				ap.setUserId(rs.getInt("user_id"));
				ap.setFullName(rs.getString("fullname"));
				ap.setGender(rs.getString("gender"));
				ap.setAge(rs.getString("age"));
				ap.setAppoinDate(rs.getString("appoint_date"));
				ap.setEmail(rs.getString("email"));
				ap.setPhNo(rs.getString("phno"));
				ap.setDiseases(rs.getString("diseases"));
				ap.setDoctorId(rs.getInt("doctor_id"));
				ap.setAddress(rs.getString("address"));
				ap.setStatus(rs.getString("status"));
				ap.setPrescription(getOptionalString(rs, "prescription"));
				list.add(ap);
				
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public List<Appointment> getAllAppointmentByDoctorLogin(int doctorId){
		List<Appointment> list = new ArrayList<Appointment>();	
		Appointment ap = null;
		
		try {
			
			String sql="select * from appointment where doctor_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1,doctorId);
			
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				ap=new Appointment();
				ap.setId(rs.getInt("id"));
				ap.setUserId(rs.getInt("user_id"));
				ap.setFullName(rs.getString("fullname"));
				ap.setGender(rs.getString("gender"));
				ap.setAge(rs.getString("age"));
				ap.setAppoinDate(rs.getString("appoint_date"));
				ap.setEmail(rs.getString("email"));
				ap.setPhNo(rs.getString("phno"));
				ap.setDiseases(rs.getString("diseases"));
				ap.setDoctorId(rs.getInt("doctor_id"));
				ap.setAddress(rs.getString("address"));
				ap.setStatus(rs.getString("status"));
				ap.setPrescription(getOptionalString(rs, "prescription"));
				list.add(ap);
				
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}

	public List<Appointment> getAllAppointments() {
		List<Appointment> list = new ArrayList<Appointment>();
		Appointment ap = null;
		try {
			String sql = "select * from appointment";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				ap = new Appointment();
				ap.setId(rs.getInt("id"));
				ap.setUserId(rs.getInt("user_id"));
				ap.setFullName(rs.getString("fullname"));
				ap.setGender(rs.getString("gender"));
				ap.setAge(rs.getString("age"));
				ap.setAppoinDate(rs.getString("appoint_date"));
				ap.setEmail(rs.getString("email"));
				ap.setPhNo(rs.getString("phno"));
				ap.setDiseases(rs.getString("diseases"));
				ap.setDoctorId(rs.getInt("doctor_id"));
				ap.setAddress(rs.getString("address"));
				ap.setStatus(rs.getString("status"));
				ap.setPrescription(getOptionalString(rs, "prescription"));
				list.add(ap);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean updateStatus(int id, int doctorId, String status) {
		boolean f = false;
		try {
			String sql = "update appointment set status=? where id=? and doctor_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, status);
			ps.setInt(2, id);
			ps.setInt(3, doctorId);
			int i = ps.executeUpdate();
			if (i == 1) {
				f = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	
	public boolean updateStatusAndPrescription(int id, int doctorId, String status, String prescription) {
		boolean f = false;
		try {
			String sql = "update appointment set status=?, prescription=? where id=? and doctor_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, status);
			ps.setString(2, prescription);
			ps.setInt(3, id);
			ps.setInt(4, doctorId);
			int i = ps.executeUpdate();
			if (i == 1) {
				f = true;
			}
		} catch (SQLException se) {
			// Backward compatibility for DBs where prescription column is not added yet.
			try {
				String sql = "update appointment set status=? where id=? and doctor_id=?";
				PreparedStatement ps = conn.prepareStatement(sql);
				ps.setString(1, status);
				ps.setInt(2, id);
				ps.setInt(3, doctorId);
				int i = ps.executeUpdate();
				if (i == 1) {
					f = true;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}

	private String getOptionalString(ResultSet rs, String columnName) {
		try {
			String value = rs.getString(columnName);
			return value == null ? "" : value;
		} catch (SQLException e) {
			return "";
		}
	}
	
}
