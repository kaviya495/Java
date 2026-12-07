package com.java.basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PreparedStatementqn2 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
				
		//Accept student ID and update the mark.
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the id :");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter the new mark :");
			int mark = sc.nextInt();
			sc.nextLine();
			
			String sql = "UPDATE Students SET mark = ?  WHERE id  = ?";
			
			PreparedStatement ps  = con.prepareCall(sql);
			
			ps.setInt(1, mark);
			ps.setInt(2,id);
			
			int rows = ps.executeUpdate();
			
			System.out.println(rows + " rows updated");
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}

}
