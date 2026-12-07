package com.java.basics;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CallableStatementqn02 {
	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/StudentDB1";
		String username = "root";
		String password = "Kaviya_27";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
            CallableStatement cs =
                con.prepareCall("{CALL sp_UpdateMark(?,?)}");

            cs.setInt(1, 6);
            cs.setInt(2 ,300);
         
            cs.executeUpdate();

            System.out.println("Mark updated successfully!");

            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}
}
