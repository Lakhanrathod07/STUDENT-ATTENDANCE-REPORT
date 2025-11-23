<%@ page import="java.util.*, com.attendance.model.Student, com.attendance.model.Subject" %>
<!DOCTYPE html>
<html>
<head>
    <title>Mark Attendance</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        select, input { padding: 5px; margin: 5px; }
    </style>
</head>
<body>

<h2>Mark Attendance</h2>

<form action="AttendanceServlet" method="post">
    Student:
    <select name="student">
        <%
            List<Student> slist = (List<Student>) request.getAttribute("students");
            if(slist != null){
                for(Student s : slist){
        %>
        <option value="<%=s.getId()%>"><%=s.getName()%> - <%=s.getRoll()%></option>
        <%
                }
            }
        %>
    </select>

    Subject:
    <select name="subject">
        <%
            List<Subject> sublist = (List<Subject>) request.getAttribute("subjects");
            if(sublist != null){
                for(Subject s : sublist){
        %>
        <option value="<%=s.getId()%>"><%=s.getName()%></option>
        <%
                }
            }
        %>
    </select>

    Status:
    <select name="status">
        <option value="Present">Present</option>
        <option value="Absent">Absent</option>
    </select>

    <br><br>
    <input type="submit" value="Save Attendance">
</form>

<br><br>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
