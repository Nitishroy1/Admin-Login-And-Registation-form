package com.book.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.pack1.DBConnect;

public class UpdateBookDAO {
public int addBook(BookBean b) {
		
		int rowCount=0;
		try {
			Connection con =DBConnect.getConnect();
			PreparedStatement pstmt=con.prepareStatement("update book set bookname=?,authorname=?,bookprice=?,bookqut=? where bookid=? ");
			pstmt.setString(5, b.getBookId());
			pstmt.setString(1, b.getBookName());
			pstmt.setString(2, b.getBookAuthorName());
			pstmt.setString(3, b.getBookPrice());
			pstmt.setString(4, b.getBookQty());
			
			rowCount = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}


}
