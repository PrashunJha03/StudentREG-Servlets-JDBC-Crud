
package com.student;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DeleteServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            StudentDAO dao = new StudentDAO();

            dao.deleteStudent(id);

            response.sendRedirect("StudentServlet");

        } catch (Exception e) {

            throw new ServletException(e);
        }
    }
}
