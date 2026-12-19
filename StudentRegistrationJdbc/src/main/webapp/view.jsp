
<%@ page import="java.util.*, com.student.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Students</title>
</head>
<body>

    <h2>All Registered Students</h2>

    <a href="register.html">Add New Student</a>

    <br><br>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Age</th>
            <th>Action</th>
        </tr>

        <%
            List<Student> students =
                (List<Student>) request.getAttribute("students");

            if (students != null && !students.isEmpty()) {

                for (Student s : students) {
        %>

        <tr>

            <td><%= s.getId() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getEmail() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getAge() %></td>

            <td>

                <a href="StudentServlet?action=edit&id=<%= s.getId() %>">
                    Edit
                </a>

                |

                <form action="DeleteServlet" method="post"
                      style="display:inline;">

                    <input type="hidden" name="id"
                           value="<%= s.getId() %>">

                    <input type="submit" value="Delete">

                </form>

            </td>

        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="6">No students registered yet.</td>
        </tr>

        <%
            }
        %>

    </table>

    <br>

    <a href="register.html">Back to Registration</a>

</body>
</html>
