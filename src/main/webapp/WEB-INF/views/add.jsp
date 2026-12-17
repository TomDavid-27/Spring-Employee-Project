<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>

	<form action = "${pageContext.request.contextPath}/employees/add" method="post">

		Name:<input type="text" name="name" required><br> Date Of
		Birth:<input type="date" name="dob"
			max="<%=java.time.LocalDate.now().minusYears(18)%>" required><br>
		Position:<input type="text" name="position" required><br>
		
		Department:<select name="department_id" required>
			<option value="">== Select Department ==</option>

			<c:forEach var="dep" items="${departments}">
				<option value="${dep.id}">${dep.name}</option>
			</c:forEach>

		</select> <input type="submit" value="Add">

	</form>
	<%
	String error = (String) request.getAttribute("error");

	if (error != null) {
	%>
	<p style="color: red;"><%=error%></p>
	<%
	}
	%>
</body>
</html>