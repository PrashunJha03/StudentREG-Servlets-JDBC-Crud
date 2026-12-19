
package com.student;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UpdateServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            int age = Integer.parseInt(request.getParameter("age"));

            Student s = new Student(name, email, course, age);

            s.setId(id);

            StudentDAO dao = new StudentDAO();

            dao.updateStudent(s);

            response.sendRedirect("StudentServlet");

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}
