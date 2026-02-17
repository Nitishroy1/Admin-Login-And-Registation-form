package com.pack1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class AdminLoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	
		AdminLoginDAO ad=new AdminLoginDAO();
		ArrayList<AdminBean> al = ad.getAdminLog_Data();
		String a_name=req.getParameter("aname");
		String a_pwd=req.getParameter("pwd");
		
		boolean islogin=false;
		Iterator<AdminBean> it=al.iterator();
		 
		while(it.hasNext()) {
			AdminBean ab =it.next();
			
			if(ab.getA_name().equals(a_name) && ab.getA_pass().equals(a_pwd)) {
				
				islogin=true;
				break;
			}
		}
		
		if(islogin) {
			req.setAttribute("msg", "Login Succesfull...");
			req.getRequestDispatcher("Book.jsp").forward(req, res);
		}
		else {
			req.setAttribute("msg", "Login fail Admin Not Avelable..");
			req.getRequestDispatcher("Admin_login.jsp").forward(req, res);
		}
		
		
	}
}
