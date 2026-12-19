
package com.student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            int age = Integer.parseInt(request.getParameter("age"));

            Student s = new Student(name, email, course, age);

            StudentDAO dao = new StudentDAO();

            dao.insertStudent(s);

            response.sendRedirect("success.jsp");

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}
