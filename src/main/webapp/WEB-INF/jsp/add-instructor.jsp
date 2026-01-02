<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Instructor</title>
</head>
<body>
<h2>Add Instructor</h2>
<form action="/admin/instructor" method="post">
    <label>Name:</label>
    <input type="text" name="name" required/><br/>

    <label>Email:</label>
    <input type="email" name="email" required/><br/>

    <label>Select Courses to Assign:</label><br/>
    <select name="courseIds" multiple size="5">
        <c:forEach var="course" items="${courses}">
            <option value="${course.id}">${course.name}</option>
        </c:forEach>
    </select><br/><br/>

    <input type="submit" value="Add Instructor"/>
</form>

<a href="/admin/all">Back to Dashboard</a>
</body>
</html>

