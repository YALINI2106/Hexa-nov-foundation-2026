package com.repository;

import com.dto.InstructorCourseDto;
import com.utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {

    public int getInstructorId(String username) {

        int instructorId = -1;

        String sql = """
            SELECT i.id
            FROM instructor i
            JOIN users u ON i.user_id = u.id
            WHERE u.username = ?
            """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                instructorId = rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return instructorId;
    }

    public List<InstructorCourseDto> getInstructorCourses(int instructorId) {

        List<InstructorCourseDto> courses = new ArrayList<>();

        String sql = """
            SELECT c.id, c.name, d.name AS department_name
            FROM course c
            JOIN department d ON c.department_id = d.id
            WHERE c.instructor_id = ?
            """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, instructorId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                InstructorCourseDto dto = new InstructorCourseDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department_name")
                );

                courses.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courses;
    }

    public boolean updateProfile(String username, String email, String contact) {

        String sql = """
            UPDATE contact c
            JOIN instructor i ON c.id = i.contact_id
            JOIN users u ON i.user_id = u.id
            SET c.main_email = ?, c.main_phone = ?
            WHERE u.username = ?
            """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, contact);
            ps.setString(3, username);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
