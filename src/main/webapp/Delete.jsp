<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
    <tr>
        <th>ID</th><th>Name</th><th>Email</th><th>Action</th>
    </tr>
    <forEach var="student" items="${students}">
        <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.mail}</td>
            <td>
                <%-- Show delete button only if logged-in user is admin and not deleting themselves --%>
                <if test="${isAdmin && student.id != currentUser.id}">
                    <form action="Delete" method="post" style="display:inline;">
                        <input type="hidden" name="id" value="${student.id}">
                        <button type="submit" onclick="return confirm('Are you sure you want to delete this user?');">Delete</button>
                    </form>
                </if>
            </td>
        </tr>
    </forEach>
</table>

</body>
</html>