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
   String data=(String)request.getAttribute("msg");
   out.println(data);
   %>
   <br><br>
   <a href="addbook.html">ADD BOOK?</a><br><br>
   <a href="deletBook.html">DELET BOOK?</a><br><br>
   <a href="updateBook.html">UPDATE BOOK</a><br><br>
   <a href="viewBook.html">VIEW ALLBOOK</a><br><br>
   </h3>
</body>
</html>