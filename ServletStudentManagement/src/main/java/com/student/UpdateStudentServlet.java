package com.student;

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
 * Servlet implementation class UpdateStudentServlet
 */
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public UpdateStudentServlet() {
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

	        int id = Integer.parseInt(request.getParameter("id"));

	        String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String course = request.getParameter("course");

	        try {
	            Connection con = DBConnection.getConnection();

	            PreparedStatement ps = con.prepareStatement(
	                "UPDATE student SET name=?, email=?, course=? WHERE id=?"
	            );

	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, course);
	            ps.setInt(4, id);

	            int result = ps.executeUpdate();

	            if (result > 0) {
	                out.println("<h2>Student Updated Successfully!</h2>");
	            } else {
	                out.println("<h2>Student ID Not Found!</h2>");
	            }

	            ps.close();
	            con.close();

	        } catch (Exception e) {
	            out.println("Error: " + e.getMessage());
	        }
	}

}
