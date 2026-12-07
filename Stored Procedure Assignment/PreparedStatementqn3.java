package com.java.basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementqn3 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
				
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the id :");
			int id = sc.nextInt();
			sc.nextLine();
			
		
			String sql = "SELECT * FROM Students WHERE id = ?";
			
			PreparedStatement ps  = con.prepareCall(sql);
		
			ps.setInt(1,id);

			ResultSet rs = ps.executeQuery();
			
			 if(rs.next()) {
				 System.out.println("Id : " + rs.getInt("id"));
				 System.out.println("Name : " + rs.getString("name"));
				 System.out.println("Mark : " + rs.getInt("mark"));
				 System.out.println("City : " + rs.getString("city"));
			 }else {
			
			System.out.println("Student not found");
			 }
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}
}
