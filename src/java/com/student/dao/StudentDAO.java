/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.student.dao; 
import com.student.model.Student; 
import com.student.util.DBConnection; 
import java.sql.Connection; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import java.sql.SQLException; 
import java.util.ArrayList; 
import java.util.List; 
public class StudentDAO { 
// READ: Fetch all students from the database 
public List<Student> getAllStudents() throws SQLException { 
List<Student> list = new ArrayList<>(); 
String sql = "SELECT id, matric_no, name, email, program FROM students ORDER BY id DESC"; 

        try (Connection conn = DBConnection.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql); 
             ResultSet rs = ps.executeQuery()) { 
 
            while (rs.next()) { 
                Student s = new Student( 
                    rs.getInt("id"), 
                    rs.getString("matric_no"), 
                    rs.getString("name"), 
                    rs.getString("email"), 
                    rs.getString("program") 
                ); 
                list.add(s); 
            } 
        } 
        return list; 
    } 
}