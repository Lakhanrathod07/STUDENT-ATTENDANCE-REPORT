package com.attendance.dao;

import java.sql.*;
import java.util.*;
import com.attendance.model.Student;
import com.attendance.util.DBConnection;

public class StudentDAO {

    public static void addStudent(String name, String roll, String className){
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, roll_no, class) VALUES(?,?,?)");
            ps.setString(1, name);
            ps.setString(2, roll);
            ps.setString(3, className);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public static List<Student> getStudents(){
        List<Student> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Student s = new Student();
                s.setId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setRoll(rs.getString("roll_no"));
                s.setClassName(rs.getString("class"));
                list.add(s);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
}
