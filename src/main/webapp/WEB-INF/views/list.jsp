<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<style>
table {
	border-collapse: collapse;
	width: 100%;
}

th, td {
	border: 1px solid black;
	padding: 8px;
}
</style>
<body>
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>DOB</th>
			<th>Position</th>
			<th>Department</th>

		</tr>
		<c:forEach var="emp" items="${employees}" varStatus="status">
			<tr>
				<td>${status.count}</td>
				<td>${emp.name}</td>
				<td>${emp.dob}</td>
				<td>${emp.position}</td>
				<td>${emp.department}</td>
				<td><a href="${pageContext.request.contextPath}/employees/edit?id=${emp.id}">Edit</a>
					| <a href="${pageContext.request.contextPath}/employees/delete?id=${emp.id}">Delete</a>
					 | <a href="${pageContext.request.contextPath}/ViewProfileServlet?id=${emp.id}">Proflie</a>
					
				</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>