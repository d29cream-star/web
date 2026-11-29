<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>index</title>
</head>
<body>
	<button id="btn">버튼</button>

	<script>
	 document.querySelector("#btn").onclick = () =>{
		 location.href="http://127.0.0.1:8888/practice/views/Fruits.do"
	 }
	 </script>

 	<a href="http://127.0.0.1:8888/practice/views/Fruits.do">a태그</a>
 	
 	<form action="practice/views/Fruits.do" method="GET">
 	<input type="text"name="query"/>
 	<button type="submit">확인</button>
 	
 	</form>
</body>
</html>