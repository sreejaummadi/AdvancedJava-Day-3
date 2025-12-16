package com.codegnan.jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteRecordsFromuser {
	private static final String url="jdbc:mysql://localhost:3306/jfs42advjava";
	private static final String username ="root";
	private static final String password="root2";
	public static void main(String[] args) {
		try(Connection con=DriverManager.getConnection(url, username, password);
				Statement st=con.createStatement()){
			/*delete one record
			Scanner sc =new Scanner(System.in);
			System.out.println("Enter Employee Id to Delete");
			int num=sc.nextInt();
			String query ="delete from employee where eno="+num+"";*/
			Scanner sc =new Scanner(System.in);
			System.out.println("Enter Threshold Salary");
			double salary=sc.nextDouble();
			String sqlQuery="delete from employee where esal<"+salary+"";
			int rowsAffected=st.executeUpdate(sqlQuery);
			if(rowsAffected==1) {
				System.out.println("Records deleted successfully");
			}else {
				System.out.println("Record deleted failed");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
