<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:set var="marks" value="55"/>
	<c:if test="${marks >= 40}">      <!--  same as If condition -->
		Student Passed
	</c:if>
	<c:if test="${marks < 40}">
		Student Failed
	</c:if>
	
	<!--  Loops -->
	<c:forEach var="i" begin="1" end="5">
		Hello, World ${i} <br>
	</c:forEach>
	
</body>
</html>