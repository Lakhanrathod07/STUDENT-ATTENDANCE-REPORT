<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Student Attendance System</title>
    <style>
        body {
            font-family: Arial;
            padding: 20px;
        }
        h2 {
            color: darkblue;
        }
        .menu a {
            display: block;
            width: 250px;
            padding: 10px;
            margin: 10px 0;
            text-decoration: none;
            background: #1976D2;
            color: white;
            border-radius: 5px;
            text-align: center;
        }
        .menu a:hover {
            background: #0D47A1;
        }
    </style>
</head>
<body>

    <h2>Welcome to Student Attendance & Report System</h2>

    <div class="menu">
        <a href="student.jsp">➤ Manage Students</a>
        <a href="subject.jsp">➤ Manage Subjects</a>
        <a href="attendance.jsp">➤ Mark Attendance</a>
        <a href="report.jsp">➤ View Attendance Report</a>
        <a href="index.jsp">➤ Logout</a>
    </div>

</body>
</html>
