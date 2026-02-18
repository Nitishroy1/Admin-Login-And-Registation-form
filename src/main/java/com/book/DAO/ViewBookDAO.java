package com.book.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.pack1.DBConnect;

public class ViewBookDAO {
	
	ArrayList<BookBean> list=new ArrayList<>();
	
	
	public ArrayList<BookBean> viewBook(){
	
	try {
		Connection con=DBConnect.getConnect();
		PreparedStatement pstmt = con.prepareStatement("select * from book");
		ResultSet rs = pstmt.executeQuery();
		while(rs.next()) {
			BookBean b=new BookBean();
			b.setBookId(rs.getString(1));
			b.setBookName(rs.getString(2));
			b.setBookAuthorName(rs.getString(3));
			b.setBookPrice(rs.getString(4));
			b.setBookQty(rs.getString(5));
			list.add(b);
		}
		
	}
	catch(Exception e) {
		
	}
	
  return list;
}
}

