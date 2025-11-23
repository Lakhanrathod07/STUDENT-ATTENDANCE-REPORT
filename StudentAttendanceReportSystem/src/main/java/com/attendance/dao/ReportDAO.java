package com.attendance.dao;

import java.sql.*;
import java.util.*;
import com.attendance.util.DBConnection;

public class ReportDAO {

    public static List<String[]> getReport(){
        List<String[]> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT s.name AS student_name, sub.subject_name, a.status " +
                "FROM attendance_records a " +
                "JOIN students s ON a.student_id = s.student_id " +
                "JOIN subjects sub ON a.subject_id = sub.subject_id"
            );

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                String row[] = {
                        rs.getString("student_name"),
                        rs.getString("subject_name"),
                        rs.getString("status")
                };
                list.add(row);
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}
