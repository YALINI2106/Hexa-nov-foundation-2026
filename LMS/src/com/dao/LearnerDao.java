
package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerEnrollmentDto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface LearnerDao {

    List<LearnerEnrollmentDto> viewEnrolledCourses(int userId);

    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<CourseInstructorStatDto> viewCoursesByInstructorV2();

    void enrollLearner(int userId, int courseId, BigDecimal amountPaid, String coupon);

    void updateProfile(int userId, String username,String mainPhone, String city,String state, String zipcode) throws SQLException;
}
