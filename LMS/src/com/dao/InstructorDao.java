package com.dao;

import com.dto.InstructorCourseDto;

import java.util.List;

public interface InstructorDao {

    int getInstructorId(String username);

    List<InstructorCourseDto> getInstructorCourses(int instructorId);
    boolean updateProfile(String username, String email, String contact);

}