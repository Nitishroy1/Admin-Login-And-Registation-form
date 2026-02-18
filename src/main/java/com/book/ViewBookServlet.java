package com.book;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.book.DAO.BookBean;
import com.book.DAO.ViewBookDAO;

@WebServlet("/view")
public class ViewBookServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ViewBookDAO vb=new ViewBookDAO();
		ArrayList<BookBean> viewBook = vb.viewBook();
		req.setAttribute("list", viewBook);
		req.setAttribute("msg", "Book data view  Susesfull.. you have other option also.!!!");
		req.getRequestDispatcher("view.jsp").forward(req, resp);
	}

}
