package com.book.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.pack1.DBConnect;

public class AddBookDAO {
	public int addBook(BookBean b) {
		
		int rowCount=0;
		try {
			Connection con =DBConnect.getConnect();
			PreparedStatement pstmt=con.prepareStatement("insert into book values(?,?,?,?,?)");
			pstmt.setString(1, b.getBookId());
			pstmt.setString(2, b.getBookName());
			pstmt.setString(3, b.getBookAuthorName());
			pstmt.setString(4, b.getBookPrice());
			pstmt.setString(5, b.getBookQty());
			
			rowCount = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}

}
