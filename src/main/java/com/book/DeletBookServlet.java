package com.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.book.DAO.AddBookDAO;
import com.book.DAO.BookBean;
import com.book.DAO.DeletBookDAO;
@WebServlet("/delete")
public class DeletBookServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=req.getParameter("bookid");
		DeletBookDAO db=new DeletBookDAO();
		int rowCount=db.deletBook(id);
		if(rowCount>0) {
			req.setAttribute("message", "Book Deleted Sucesfully!!!");
			req.setAttribute("msg", "Book Deleted you have other option also.!!!");
			
			req.getRequestDispatcher("bookDelet.jsp").forward(req, resp);
		}
		else {
			req.setAttribute("msg", "Book not Deleted...");
			req.getRequestDispatcher("book.jsp").forward(req, resp);
		}
		
	}

}
