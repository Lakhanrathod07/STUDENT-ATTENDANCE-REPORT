package com.attendance.servlet;

import java.io.IOException;
import java.util.List;
import com.attendance.dao.AttendanceDAO;
import com.attendance.dao.StudentDAO;
import com.attendance.dao.SubjectDAO;
import com.attendance.model.Student;
import com.attendance.model.Subject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> students = StudentDAO.getStudents();
        List<Subject> subjects = SubjectDAO.getSubjects();

        request.setAttribute("students", students);
        request.setAttribute("subjects", subjects);

        RequestDispatcher rd = request.getRequestDispatcher("attendance.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("student"));
        int subjectId = Integer.parseInt(request.getParameter("subject"));
        String status = request.getParameter("status");

        AttendanceDAO.markAttendance(studentId, subjectId, status);

        response.sendRedirect("AttendanceServlet");
    }
}
