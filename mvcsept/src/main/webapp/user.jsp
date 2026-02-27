<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
.error{
	
	color:red;
	font-size:15px;
}

</style>
</head>
<body>

	<h1>User Registration Form</h1>
	
	<form:form action="/register" method="post" modelAttribute="user">
	
		<label for="name"> Name: </label>
		<form:input path="name"/>
		<form:errors path="name" cssClass="error"/>
		<br>
		
		
		<label for="age"> Age: </label>
		<form:input path="age"/>
		<form:errors path="age" cssClass="error"/>
		<br>
		
		<label for="email"> Email: </label>
		<form:input path="email"/>
		<form:errors path="email" cssClass="error"/>
		<br>
		
		<button type="submit">Submit</button>
		
	
	
	
	</form:form>
	

</body>
</html>