package com.crud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EmployeeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        try {

	            int id = Integer.parseInt(
	                request.getParameter("emp_id"));

	            String name = request.getParameter("name");
	            String email = request.getParameter("email");
	            String department =
	                request.getParameter("department");

	            double salary = Double.parseDouble(
	                request.getParameter("salary"));

	            Connection con = DBConnection.getConnection();

	            if (con == null) {
	                throw new Exception("Database connection failed!");
	            }

	            String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";

	            PreparedStatement ps =
	                con.prepareStatement(sql);

	            ps.setInt(1, id);
	            ps.setString(2, name);
	            ps.setString(3, email);
	            ps.setString(4, department);
	            ps.setDouble(5, salary);

	            int result = ps.executeUpdate();

	            if (result > 0) {
	                out.println("<h2>Employee Registered Successfully!</h2>");
	            } else {
	                out.println("<h2>Employee Registration Failed!</h2>");
	            }

	            ps.close();
	            con.close();

	        } catch (Exception e) {

	            out.println("<h2>Employee Registration Failed!</h2>");
	            out.println("<p>" + e.getMessage() + "</p>");

	            e.printStackTrace();
	        }
	}

}
