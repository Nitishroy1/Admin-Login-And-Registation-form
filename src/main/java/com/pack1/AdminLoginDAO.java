package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AdminLoginDAO {
	ArrayList<AdminBean> list=new ArrayList();
	AdminBean ab=new AdminBean();
	public ArrayList<AdminBean> getAdminLog_Data(){
		try {
			Connection con=DBConnect.getConnect();
		     PreparedStatement pstmt=con.prepareStatement("select adminname,adminpass from adminreg");
		     
		     ResultSet rs =pstmt.executeQuery();
		     while(rs.next()) {
		    	 ab.setA_name(rs.getString(1));
		    	 ab.setA_pass(rs.getString(2));
		    	 
		    	 list.add(ab);
		     }
		     
		     
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		return list;
	}

}
