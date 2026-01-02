<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>   
<!DOCTYPE html>

<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>
</head>
<body>
<h2>Student Dashboard</h2>
<a href="/logout" style="float:right">LOGOUT</a>
<h3>Courses</h3>
<ul>
    <c:forEach var="course" items="${courses}">
        <li>${course.name} - Instructor: ${course.instructor.name}</li>
    </c:forEach>
</ul>

<h3>Students</h3>
<ul>
    <c:forEach var="student" items="${students}">
        <li>${student.name}</li>
    </c:forEach>
</ul>
</body>
</html>