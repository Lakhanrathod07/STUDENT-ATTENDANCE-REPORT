public static Connection getConnection() {
    Connection con = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver Loaded Successfully");
        con = DriverManager.getConnection(URL, USER, PASS);
        System.out.println("Connection Successful");
    } catch (Exception e) {
        e.printStackTrace();
    }
    return con;
}

