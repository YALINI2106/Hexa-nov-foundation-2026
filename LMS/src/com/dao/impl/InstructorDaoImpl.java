package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.InstructorCourseDto;
import com.repository.InstructorRepository;

import java.util.List;

public class InstructorDaoImpl implements InstructorDao {

    InstructorRepository instructorRepository =
            new InstructorRepository();

    @Override
    public int getInstructorId(String username) {
        return instructorRepository.getInstructorId(username);
    }

    @Override
    public List<InstructorCourseDto> getInstructorCourses(int instructorId) {
        return instructorRepository.getInstructorCourses(instructorId);
    }

    @Override
    public boolean updateProfile(String username, String email, String contact) {
        return instructorRepository.updateProfile(username, email, contact);

    }
}