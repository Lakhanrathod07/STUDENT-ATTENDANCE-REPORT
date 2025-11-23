package com.attendance.dao;

import java.sql.*;
import java.util.*;
import com.attendance.model.Subject;
import com.attendance.util.DBConnection;

public class SubjectDAO {

    public static void addSubject(String name){
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO subjects(subject_name) VALUES(?)");
            ps.setString(1, name);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public static List<Subject> getSubjects(){
        List<Subject> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM subjects");
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Subject s = new Subject();
                s.setId(rs.getInt("subject_id"));
                s.setName(rs.getString("subject_name"));
                list.add(s);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
}
