package com.attendance.servlet;

import java.io.IOException;
import java.util.List;
import com.attendance.dao.StudentDAO;
import com.attendance.model.Student;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String className = request.getParameter("class");

        StudentDAO.addStudent(name, roll, className);
        showStudentList(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showStudentList(request, response);
    }

    private void showStudentList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> list = StudentDAO.getStudents();
        request.setAttribute("studentList", list);
        RequestDispatcher rd = request.getRequestDispatcher("student.jsp");
        rd.forward(request, response);
    }
}
