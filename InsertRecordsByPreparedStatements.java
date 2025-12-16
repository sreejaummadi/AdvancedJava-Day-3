package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecordsByPreparedStatements {
	private static final String url="jdbc:mysql://localhost:3306/jfs42advjava";
	private static final String username ="root";
	private static final String password="root2";
	public static void main(String[] args) {
		/*String insertQuery="insert into employee(eno,ename,esal,eaddr)"
				+ "values(?,?,?,?)";*/
		//String updateQuery="update employee set ename=?,esal=? where eno=?";
		String deleteQuery="delete from employee where eno=?";
		try(Connection con=DriverManager.getConnection(url, username, password);
				PreparedStatement pst=con.prepareStatement(deleteQuery)){
			/*
			 * insertion
			 * pst.setInt(1,666);
			pst.setString(2, "ravi");
			pst.setDouble(3, 30000);
			pst.setString(4,"BNG");
			updation
			//pst.setString(1, "Nani");
			//pst.setDouble(2, 40000);
			//pst.setInt(3, 999);*/
			
			pst.setInt(1, 999);
			int rowsaffected=pst.executeUpdate();
			if(rowsaffected==1) {
				System.out.println(rowsaffected+" row deleted successfully");
			}else {
				System.out.println("rows deletion failure");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}

