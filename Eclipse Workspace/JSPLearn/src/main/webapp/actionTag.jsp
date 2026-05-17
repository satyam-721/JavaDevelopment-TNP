<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	above heading
	
	<jsp:include page="header.jsp"/>    <!-- inserting header.jsp right here -->
	
	<p>This is main content </p>
	
	<%-- jsp:forward page="redirect.html"> -->  <!-- redirect to this page (no chnage in url)--%>
	
	<%--no chnage in url --%>
	<jsp:forward page="Welcome.jsp">   
	
		<jsp:param value="satyam" name="username"/>
	
	</jsp:forward>
	
	
	
	


</body>
</html>