<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Home</h2>
	<a href="/temp?a=hello&b=123">temp</a>
	<hr />
	<h2>GET 방식 전송</h2>
	<ul>
		<li>Parameter 처리 방식</li>
		<li><a href="/temp1?a=hello&b=123">temp1 으로 값 전송</a>
		<li><a href="/temp2?a=hello&b=123">temp2 으로 값 전송</a>
		<li><a href="/temp3?a=hello&b=123">temp3 으로 값 전송</a>
		<li><a href="/temp4?a=hello&b=123">temp4 으로 값 전송</a>
		
		<li>Model로 데이터를 돌려받는 방식</li>
		<li><a href="/temp5?a=hello&b=123">temp5 으로 값 전송</a>
		<li><a href="/temp6?a=hello&b=123">temp6 으로 값 전송</a>
		<li><a href="/temp7?a=hello&b=123">temp7 으로 값 전송</a>
		
		<li>PathVariable로 데이터를 돌려받는 방식</li>
		<li><a href="/temp8/hello/123">temp8 으로 값 전송</a>
		<li><a href="/temp9/hello/123">temp9 으로 값 전송</a>
		<li><a href="/temp10/hello/123">temp10 으로 값 전송</a>
	</ul>
</body>
</html>