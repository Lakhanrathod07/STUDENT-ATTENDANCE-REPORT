<%@ page import="java.util.*, com.attendance.model.Subject" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Subjects</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        form { margin-bottom: 20px; }
        input { padding: 5px; margin: 5px; }
        table { width: 50%; border-collapse: collapse; margin-top: 10px; }
        table, td, th { border: 1px solid black; padding: 8px;}
        th { background: #1976D2; color: white; }
        a { text-decoration: none; }
    </style>
</head>
<body>

<h2>Add Subject</h2>

<form action="SubjectServlet" method="post">
    Subject Name: <input type="text" name="subject">
    <input type="submit" value="Add Subject">
</form>

<h2>Subject List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Subject Name</th>
</tr>

<%
    List<Subject> list = (List<Subject>) request.getAttribute("subjectList");
    if(list != null){
        for(Subject s : list){
%>
<tr>
    <td><%= s.getId() %></td>
    <td><%= s.getName() %></td>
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
