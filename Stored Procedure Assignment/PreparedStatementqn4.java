package com.java.basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementqn4 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the city:");
			String city = sc.nextLine();
		
	
			String sql = "SELECT * FROM Students WHERE city = ?";
			
			PreparedStatement ps  = con.prepareCall(sql);
		
			ps.setString(1,city);

			ResultSet rs = ps.executeQuery();
			
			 while(rs.next()) {
				 System.out.println("Id : " + rs.getInt("id"));
				 System.out.println("Name : " + rs.getString("name"));
				 System.out.println("Mark : " + rs.getInt("mark"));
				 System.out.println("City : " + rs.getString("city"));
				 
				 System.out.println("--------------------------");
			 }
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}

}
