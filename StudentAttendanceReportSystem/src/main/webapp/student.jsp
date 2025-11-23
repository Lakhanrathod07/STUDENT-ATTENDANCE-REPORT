<%@ page import="java.util.*, com.attendance.model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Students</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        form { margin-bottom: 20px; }
        input { padding: 5px; margin: 5px; }
        table { width: 60%; border-collapse: collapse; margin-top: 10px; }
        table, td, th { border: 1px solid black; padding: 8px;}
        th { background: #1976D2; color: white; }
        a { text-decoration: none; }
    </style>
</head>
<body>

<h2>Add Student</h2>

<form action="StudentServlet" method="post">
    Name: <input type="text" name="name">
    Roll No: <input type="text" name="roll">
    Class: <input type="text" name="class">
    <input type="submit" value="Add Student">
</form>

<h2>Student List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Roll No</th>
    <th>Class</th>
</tr>

<%
    List<Student> list = (List<Student>) request.getAttribute("studentList");
    if(list != null){
        for(Student s : list){
%>
<tr>
    <td><%= s.getId() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getRoll() %></td>
    <td><%= s.getClassName() %></td>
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
