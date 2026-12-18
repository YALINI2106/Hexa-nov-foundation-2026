
package com.repository;

import com.dto.LearnerEnrollmentDto;
import com.utility.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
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

    public void enrollLearner(int userId, int courseId ,BigDecimal amountPaid, String coupon){
        Connection con = DBConnection.dbConnect();

        String query = "SELECT id FROM learner WHERE user_id = ?";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                throw new SQLException("Learner profile not found!");
            }

            int learnerId = rs.getInt("id");

            // Step 2: Call stored procedure
            String procedure = "{CALL enroll(?, ?, ?, ?)}";

            try (CallableStatement cs = con.prepareCall(procedure)) {

                cs.setInt(1, learnerId);
                cs.setInt(2, courseId);
                cs.setBigDecimal(3, amountPaid);
                cs.setString(4, coupon);

                cs.execute();

                System.out.println("Enrollment successful!");

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateProfile(int userId, String username,
                              String mainPhone, String city,
                              String state, String zipcode)
            throws SQLException {

        Connection con = DBConnection.dbConnect();

        boolean oldAutoCommit = con.getAutoCommit();

        try {

            con.setAutoCommit(false);

            // Step 1: Get contact_id and address_id

            String query =
                    "SELECT contact_id, address_id " +
                            "FROM learner WHERE user_id = ?";

            int contactId;
            int addressId;

            try (PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("Learner not found!");
                    }

                    contactId = rs.getInt("contact_id");
                    addressId = rs.getInt("address_id");
                }
            }

            // Step 2: Update username

            String userQuery =
                    "UPDATE users SET username = ? WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(userQuery)) {

                ps.setString(1, username);
                ps.setInt(2, userId);

                ps.executeUpdate();
            }

            // Step 3: Update main phone

            String contactQuery =
                    "UPDATE contact SET main_phone = ? WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(contactQuery)) {

                ps.setString(1, mainPhone);
                ps.setInt(2, contactId);

                ps.executeUpdate();
            }

            // Step 4: Update address

            String addressQuery =
                    "UPDATE address SET city = ?, state = ?, zipcode = ? " +
                            "WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(addressQuery)) {

                ps.setString(1, city);
                ps.setString(2, state);
                ps.setString(3, zipcode);
                ps.setInt(4, addressId);

                ps.executeUpdate();
            }

            con.commit();

            System.out.println("Profile updated successfully!");

        } catch (SQLException e) {

            con.rollback();
            throw e;

        } finally {

            con.setAutoCommit(oldAutoCommit);
        }
    }
}
