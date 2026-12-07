package com.java.basics;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementqn1 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
		
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			System.out.println("Enter the id: ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the name:");
			String name = sc.nextLine();
			System.out.println("Enter the mark");
			int mark = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the city");
			String city = sc.nextLine();
			
			String sql = "INSERT INTO Students VALUES (?,?,?,?)";
			
			try(PreparedStatement ps =  con.prepareStatement(sql)){
				ps.setInt(1, id);
				ps.setString(2,name);
				ps.setInt(3, mark);
				ps.setString(4, city);
				
				int rows = ps.executeUpdate();
				
				System.out.println(rows + " row inserted");
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}


