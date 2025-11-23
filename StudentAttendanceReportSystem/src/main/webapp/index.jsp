<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance - Login</title>

    <!-- CSS INSIDE JSP -->
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
        }
        .login-box {
            width: 350px;
            background: #fff;
            padding: 25px;
            margin: 100px auto;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.2);
            border-radius: 8px;
            text-align: center;
        }
        .login-box h2 {
            margin-bottom: 20px;
            color: #007bff;
        }
        .login-box input[type="text"],
        .login-box input[type="password"] {
            width: 90%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #aaa;
            border-radius: 5px;
        }
        .login-box input[type="submit"] {
            width: 100%;
            padding: 10px;
            background: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }
        .login-box input[type="submit"]:hover {
            background: #0056b3;
        }
        .error {
            color:red;
            font-size: 14px;
            margin-bottom: 10px;
        }
    </style>
</head>
<body>

<div class="login-box">
    <h2>Admin Login</h2>

    <!-- Show Error Message -->
    <%
        String msg = request.getParameter("msg");
        if(msg != null){
    %>
        <p class="error"><%= msg %></p>
    <% } %>

    <form action="LoginServlet" method="post">
        <input type="text" name="username" placeholder="Username"><br>
        <input type="password" name="password" placeholder="Password"><br>
        <input type="submit" value="Login">
    </form>
</div>

</body>
</html>
