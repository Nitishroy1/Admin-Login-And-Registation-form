<%@page import="java.util.Iterator"%>
<%@page import="com.book.DAO.BookBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

 <center> 
   <h3>
   <%
    ArrayList<BookBean> list=(ArrayList<BookBean>)request.getAttribute("list");
    Iterator<BookBean> it=list.iterator();
    BookBean b=new BookBean();
    while(it.hasNext())
    {
    	b=it.next();
    	out.println(b.getBookId()+" "+b.getBookName()+" "+b.getBookAuthorName()+ " "+b.getBookPrice()+" "+b.getBookQty()+" <br><br>");
    	
    }
   %>
   </h3>
   <jsp:include page="Book.jsp"></jsp:include>

</body>
</html>