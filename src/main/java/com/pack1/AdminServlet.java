package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg")
public class AdminServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		AdminBean ab=new AdminBean();
		ab.setA_name(req.getParameter("aname"));
		ab.setA_pass(req.getParameter("apass"));
		ab.setA_fname(req.getParameter("fname"));
		ab.setA_lname(req.getParameter("lname"));
		ab.setA_mail(req.getParameter("mail"));
		ab.setA_phon(req.getParameter("phno"));
		
		AdminRegDAO ad=new AdminRegDAO();
		int rowCount =ad.AddAdminData(ab);
		
		if(rowCount>0) {
			req.setAttribute("msg", "Admin Record Inserted Succesfully!!..");
			req.getRequestDispatcher("AdminReg.jsp").forward(req, res);
		}
		else {
			req.setAttribute("msg", "Admin Record Not Inserted");
			req.getRequestDispatcher("AdminReg.jsp").forward(req, res);
		}
	}

}
