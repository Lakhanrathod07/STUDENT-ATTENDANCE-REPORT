package com.attendance.servlet;

import java.io.IOException;
import java.util.List;
import com.attendance.dao.SubjectDAO;
import com.attendance.model.Subject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class SubjectServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String subject = request.getParameter("subject");
        SubjectDAO.addSubject(subject);
        showSubjectList(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showSubjectList(request, response);
    }

    private void showSubjectList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Subject> list = SubjectDAO.getSubjects();
        request.setAttribute("subjectList", list);
        RequestDispatcher rd = request.getRequestDispatcher("subject.jsp");
        rd.forward(request, response);
    }
}
