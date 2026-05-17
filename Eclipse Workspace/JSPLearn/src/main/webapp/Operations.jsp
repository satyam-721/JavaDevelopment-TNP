<%@ page language="java" contentType="text/html; charset=UTF-8" import="java.util.*"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<% for(int i=1;i<=10;i++){ %>
		<i><%=i %></i>
		<br>
		
	<% } %>	
	
	
	<%! int age=19; %>
	 
	<% if (age<18){
		out.println("Cant vote");
	}else{
		out.println("Can vote");
	}
	%>


</body>
</html>