
<%@ page import="com.student.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
</head>
<body>

    <h2>Update Student Details</h2>

    <%
        Student s = (Student) request.getAttribute("student");
    %>

    <% if (s != null) { %>

    <form action="UpdateServlet" method="post">

        <input type="hidden" name="id"
               value="<%= s.getId() %>">

        Name:
        <input type="text" name="name"
               value="<%= s.getName() %>" required>
        <br><br>

        Email:
        <input type="email" name="email"
               value="<%= s.getEmail() %>" required>
        <br><br>

        Course:
        <input type="text" name="course"
               value="<%= s.getCourse() %>" required>
        <br><br>

        Age:
        <input type="number" name="age"
               value="<%= s.getAge() %>" required>
        <br><br>

        <input type="submit" value="Update Student">

    </form>

    <% } else { %>

        <p>Student record not found.</p>

    <% } %>

    <br>

    <a href="StudentServlet">Back to Student List</a>

</body>
</html>
