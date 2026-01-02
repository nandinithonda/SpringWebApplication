<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<head><title>Add Course</title></head>
<body>
<h2>Add Course</h2>
<form action="/admin/course" method="post">
    <label>Course Name:</label>
    <input type="text" name="name"/><br/>

    <br>

    <input type="submit" value="Save Course"/>
</form>
<a href="/admin/all">Back to Dashboard</a>
</body>
</html>

