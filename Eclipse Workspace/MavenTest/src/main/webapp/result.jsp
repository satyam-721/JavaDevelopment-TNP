<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<jsp:useBean id = "s" class = "com.satyam.Student" scope = "request"/>
	
	<jsp:setProperty property="name" name="s" param="name"/>
	<jsp:setProperty property="roll" name="s" param="roll"/>
	<jsp:setProperty property="marks" name="s" param="marks"/>
	
	Name: <jsp:getProperty name = "s" property = "name"/><br>
	Roll: <jsp:getProperty name = "s" property = "roll"/><br>
	Marks: <jsp:getProperty name = "s" property = "marks"/><br>
	




</body>
</html>