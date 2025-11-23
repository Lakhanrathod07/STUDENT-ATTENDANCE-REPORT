package com.attendance.dao;

import java.sql.*;
import com.attendance.util.DBConnection;

public class AttendanceDAO {

    public static void markAttendance(int studentId, int subjectId, String status){
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance_records(student_id, subject_id, status) VALUES(?, ?, ?)"
            );
            ps.setInt(1, studentId);
            ps.setInt(2, subjectId);
            ps.setString(3, status);
            ps.executeUpdate();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
