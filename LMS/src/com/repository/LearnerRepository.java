
package com.repository;

import com.dto.LearnerEnrollmentDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public List<LearnerEnrollmentDto> getEnrolledCourses(int userId) {

        List<LearnerEnrollmentDto> list = new ArrayList<>();

        String sql = """
                SELECT
                    c.name AS course_name,
                    i.name AS instructor_name
                FROM learner l
                JOIN learner_course lc
                    ON l.id = lc.learner_id
                JOIN course c
                    ON lc.course_id = c.id
                JOIN instructor i
                    ON c.instructor_id = i.id
                WHERE l.user_id = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                LearnerEnrollmentDto dto =
                        new LearnerEnrollmentDto(
                                rs.getString("course_name"),
                                rs.getString("instructor_name")
                        );

                list.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
