package com.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.book.DAO.AddBookDAO;
import com.book.DAO.BookBean;

@WebServlet("/updbook")
public class UpdateBookServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BookBean bk=new BookBean();
		bk.setBookId(req.getParameter("id"));
		bk.setBookName(req.getParameter("name"));
		bk.setBookAuthorName(req.getParameter("aname"));
		bk.setBookPrice(req.getParameter("price"));
		bk.setBookQty(req.getParameter("qty"));
		AddBookDAO ad=new AddBookDAO();
		int rowCount =ad.addBook(bk);
		if(rowCount>0) {
			req.setAttribute("message", "Book data Updated Sucesfully!!!");
			req.setAttribute("msg", "Book data Updated you have other option also.!!!");
			
			req.getRequestDispatcher("bookUpdate.jsp").forward(req, resp);
		}
		else {
			req.setAttribute("msg", "Book data not Updated...");
			req.getRequestDispatcher("book.jsp").forward(req, resp);
		}
		
	}


}
