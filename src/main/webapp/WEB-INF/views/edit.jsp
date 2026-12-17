<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/employees/edit" method="post">
	<input type="hidden" name="id" value='<c:out value="${employee.id}"></c:out>' required>
		Name:<input type="text" name="name" value='<c:out value="${employee.name}"></c:out>' required><br> 
		Date Of Birth:<input type="date" name="dob" value='<c:out value="${employee.dob}"></c:out>'
			max="<%=java.time.LocalDate.now().minusYears(18)%>" required><br>
		Position:<input type="text" name="position" value='<c:out value="${employee.position}"></c:out>' required><br>
		Department:<select name="department_id" required>
	<c:forEach var="dept" items="${departments}">
		<option value="${dept.id}" ${dept.id == employee.department_id ? 'selected' : ''}>
			<c:out value="${dept.name}" />
		</option>
	</c:forEach>
</select>
		<input type="submit" value="Update">

	</form>
</body>
</html>