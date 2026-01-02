<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
</head>
<body>
<h2>Add Student</h2>

<form action="/instructor/student" method="post">
    <label>Student Name:</label>
    <input type="text" name="name" required/><br/>

    <label>Email:</label>
    <input type="email" name="email" required/><br/>

    <label>Select Course:</label>
    <select name="courseId">
        <c:forEach var="course" items="${courses}">
            <option value="${course.id}">${course.name}</option>
        </c:forEach>
    </select><br/><br/>

    <input type="submit" value="Add Student"/>
</form>

<a href="/instructor/dashboard">Back to Dashboard</a>
</body>
</html>
