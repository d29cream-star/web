<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	  <c:choose>
	    <c:when test="${empty list}">
		<p>빈 리스트입니다.</p>
		</c:when>	
	<c:otherwise test="${list ne null}">
		<c:forEach var="p" items="${list}">
		<p>${p}</p>
		</c:forEach>
	
	</c:otherwise>
	   </c:choose>


</body>
</html>