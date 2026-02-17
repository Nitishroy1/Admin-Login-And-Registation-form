package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminRegDAO {
public int AddAdminData(AdminBean ab) {
	int rowCount=0;
	
	try {
		Connection con=DBConnect.getConnect();
		 PreparedStatement pstmt =con.prepareStatement("Insert into adminreg values(?,?,?,?,?,?)");
		 pstmt.setString(1, ab.getA_name());
		 pstmt.setString(2, ab.getA_pass());
		 pstmt.setString(3, ab.getA_fname());
		 pstmt.setString(4, ab.getA_lname());
		 pstmt.setString(5, ab.getA_mail());
		 pstmt.setString(6, ab.getA_phon());
		 
		rowCount= pstmt.executeUpdate();
	} catch (Exception e) {
		// TODO: handle exception
	}
	return rowCount;
}
}
