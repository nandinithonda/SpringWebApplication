
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Instructor Dashboard</title></head>
<body>
<h2>Instructor Dashboard</h2>
<a href="/login" style="float:right">LOGOUT</a>
<br>
<a href="/instructor/add-student" style="float:right">Add New Student</a>
<br>
<h3>Courses</h3>
<ul>
    <c:forEach var="course" items="${courses}">
        <li>${course.name}</li>
    </c:forEach>
</ul>

<h3>Students</h3>
<ul>
    <c:forEach var="student" items="${students}">
        <li>${student.name} - 
            <c:forEach var="course" items="${student.course}">
                ${course.name}<br>
            </c:forEach>
        </li>
    </c:forEach>
</ul>


</body>
</html>
