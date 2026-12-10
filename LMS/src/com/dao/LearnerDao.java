
package com.dao;

import com.dto.CourseDto;
import com.dto.LearnerEnrollmentDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {

    List<LearnerEnrollmentDto> viewEnrolledCourses(int userId);

    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

}
