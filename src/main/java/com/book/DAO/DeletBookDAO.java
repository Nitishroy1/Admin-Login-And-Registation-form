package com.book.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.pack1.DBConnect;

public class DeletBookDAO {
	
	public int deletBook(String id) {
		int rowCount=0;
		try {
			Connection con=DBConnect.getConnect();
		    PreparedStatement pstmt=con.prepareStatement("delete book where bookid=?");
		    pstmt.setString(1, id);
		   rowCount= pstmt.executeUpdate();
		   
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
	}
	

}
