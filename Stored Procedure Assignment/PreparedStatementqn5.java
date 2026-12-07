package com.java.basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PreparedStatementqn5 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
				
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the id:");
			int id = sc.nextInt();
			sc.nextLine();
		
	
			String sql = "DELETE FROM Students WHERE id = ?";
			
			PreparedStatement ps  = con.prepareCall(sql);
		
			ps.setInt(1,id);

			
			int rows = ps.executeUpdate();
			
			System.out.println(rows + " rows deleted");

			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}
}
