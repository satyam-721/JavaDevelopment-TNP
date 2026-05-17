<%@ page language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Basic JSP Form</title>

    <link rel="stylesheet" href="style.css"/>

</head>
<body>

	<%
		String name = request.getParameter("username");   //This request is initialised by jsp container
//		response.sendRedirect("redirect.html");
	%>
	
	<%= name %>
	
	<%! int a = 100; 
		int b = 200;
	%>
	
	Sum is: <%= a+b %>
	


</body>
</html>
