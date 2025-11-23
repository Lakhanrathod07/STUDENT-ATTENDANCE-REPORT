<%@ page import="java.util.*, com.attendance.model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Attendance Report</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { border-collapse: collapse; width: 70%; }
        table, th, td { border: 1px solid black; padding: 10px; }
        th { background-color: #1976D2; color: white; }
        a { text-decoration: none; }
    </style>
</head>
<body>

<h2>Attendance Report</h2>

<table>
<tr>
    <th>Student Name</th>
    <th>Subject</th>
    <th>Status</th>
</tr>

<%
    List<String[]> report = (List<String[]>) request.getAttribute("reportList");
    if(report != null){
        for(String[] r : report){
%>
<tr>
    <td><%= r[0] %></td>
    <td><%= r[1] %></td>
    <td><%= r[2] %></td>
</tr>
<% 
        }
    }
%>

</table>

<br><br>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
