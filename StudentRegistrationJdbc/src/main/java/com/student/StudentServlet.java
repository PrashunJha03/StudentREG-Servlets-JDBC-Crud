
package com.student;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class StudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String action = request.getParameter("action");

            StudentDAO dao = new StudentDAO();

            if ("edit".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                Student s = dao.getStudentById(id);

                request.setAttribute("student", s);

                request.getRequestDispatcher("edit.jsp")
                       .forward(request, response);

            } else {

                List<Student> list = dao.getAllStudents();

                request.setAttribute("students", list);

                request.getRequestDispatcher("view.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}
