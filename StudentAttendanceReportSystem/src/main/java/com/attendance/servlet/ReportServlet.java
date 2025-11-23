package com.attendance.servlet;

import java.io.IOException;
import java.util.List;
import com.attendance.dao.ReportDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> reportList = ReportDAO.getReport();
        request.setAttribute("reportList", reportList);

        RequestDispatcher rd = request.getRequestDispatcher("report.jsp");
        rd.forward(request, response);
    }
}
