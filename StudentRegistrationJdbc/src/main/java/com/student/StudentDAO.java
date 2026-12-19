
package com.student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // CREATE: Insert student
    public void insertStudent(Student s) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO student(name,email,course,age) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setInt(4, s.getAge());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // READ: Get all students
    public List<Student> getAllStudents() throws Exception {

        List<Student> list = new ArrayList<Student>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM student";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Student s = new Student();

            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setCourse(rs.getString("course"));
            s.setAge(rs.getInt("age"));

            list.add(s);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }

    // READ: Get student by ID
    public Student getStudentById(int id) throws Exception {

        Student s = null;

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM student WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            s = new Student();

            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setCourse(rs.getString("course"));
            s.setAge(rs.getInt("age"));
        }

        rs.close();
        ps.close();
        con.close();

        return s;
    }

    // UPDATE: Update student
    public void updateStudent(Student s) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE student SET name=?, email=?, course=?, age=? WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setInt(4, s.getAge());
        ps.setInt(5, s.getId());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    // DELETE: Delete student
    public void deleteStudent(int id) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM student WHERE id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}
