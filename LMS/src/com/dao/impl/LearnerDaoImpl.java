package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerEnrollmentDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public List<LearnerEnrollmentDto> viewEnrolledCourses(int userId) {
        return learnerRepository.getEnrolledCourses(userId);
    }


    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));

    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() { // group by using SQL
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }

    @Override
    public void enrollLearner(int userId, int courseId, BigDecimal amountPaid, String coupon) {
        learnerRepository.enrollLearner( userId,  courseId,amountPaid,coupon);
    }

    @Override
    public void updateProfile(int userId, String username, String mainPhone, String city, String state, String zipcode)
            throws SQLException {

        learnerRepository.updateProfile(userId,username,mainPhone,city,state,zipcode);
    }
}