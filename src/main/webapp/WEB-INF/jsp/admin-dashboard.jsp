<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Admin Dashboard</title></head>
<meta charset="UTF-8">
<body>
<h2>Admin Dashboard</h2>
<a href="/login" style="float:right">Logout</a>
<br>
<a href="/admin/add-course" style="float:right">Add New Course</a>
<br>
<a href="/admin/add-instructor" style="float:right">Add Instructor</a>
<h3>Courses</h3>
<ul>
    <c:forEach var="course" items="${courses}">
        <li>${course.name} - Instructor: ${course.instructor.name}</li>
    </c:forEach>
</ul>

<h3>Instructors</h3>
<ul>
    <c:forEach var="instr" items="${instructors}">
        <li>${instr.name}</li>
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
