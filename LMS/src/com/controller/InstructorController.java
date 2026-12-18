package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.InstructorCourseDto;

import java.util.List;
import java.util.Scanner;

public class InstructorController {

    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();

    public void process(String username) {

        while (true) {

            System.out.println("--------------INSTRUCTOR MENU--------------");
            System.out.println("1. Show instructor courses");
            System.out.println("2. Update profile");
            System.out.println("0. Exit");
            System.out.println("-------------------------------------------");

            int input = sc.nextInt();

            switch (input) {

                case 1 -> {
                    showCourses(username);
                }

                case 2 -> {
                    updateProfile(username);
                }

                case 0 -> {
                    return;
                }

                default -> {
                    System.out.println("Invalid choice, try again");
                }
            }
        }
    }

    public void showCourses(String username) {

        int instructorId = instructorDao.getInstructorId(username);

        List<InstructorCourseDto> courses =
                instructorDao.getInstructorCourses(instructorId);

        if (courses.isEmpty()) {
            System.out.println("No courses assigned to you");
            return;
        }

        System.out.println("Your Courses:");

        courses.stream().forEach(course -> {
            System.out.println("Course ID: " + course.courseId());
            System.out.println("Course Name: " + course.courseName());
            System.out.println("Department: " + course.departmentName());
            System.out.println("--------------------------------");
        });
    }
    public void updateProfile(String username) {
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        System.out.print("Enter new primary contact: ");
        String contact = sc.nextLine();

        boolean updated = instructorDao.updateProfile(username, email, contact);

        if (updated) {
            System.out.println("Profile updated successfully!");
        } else {
            System.out.println("Profile update failed.");
        }
    }
}