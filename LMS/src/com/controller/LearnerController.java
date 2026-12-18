
package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.LearnerEnrollmentDto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {

    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(int userId) {

        while (true) {

            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor Stat");
            IO.println("5. Update profile");
            IO.println("0. Exit");
            IO.println("------------------------------------------");

            int input = sc.nextInt();

            if (input == 0) break;

            switch (input) {

                case 1 -> {

                    List<LearnerEnrollmentDto> list =
                            learnerDao.viewEnrolledCourses(userId);

                    if (list.isEmpty()) {

                        IO.println("No courses enrolled yet!");

                    } else {

                        IO.println("------ Your Enrolled Courses ------");

                        list.forEach(System.out::println);
                    }
                }

                case 2 -> {
                    // Enroll in a course
                    System.out.println("Enter Course ID:");
                    int courseId = sc.nextInt();

                    System.out.println("Enter Amount Paid:");
                    BigDecimal amountPaid = sc.nextBigDecimal();

                    sc.nextLine(); // Consume newline

                    System.out.println("Enter Coupon Code:");
                    String coupon = sc.nextLine();


                        learnerDao.enrollLearner(
                                userId, courseId, amountPaid, coupon
                        );

                }

                case 3 -> {

                    Map<String, List<CourseDto>> map =
                            learnerDao.viewCoursesByInstructorV1();

                    for (String key : map.keySet()) {

                        IO.println("Instructor: " + key.toUpperCase());

                        List<CourseDto> courses = map.get(key);

                        IO.println("-- Courses taught by instructor " + key);

                        courses.forEach(System.out::println);
                    }
                }
                case 4->{
                    List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                }
                case 5 -> {

                    sc.nextLine();

                    System.out.println("Enter New Username:");
                    String username = sc.nextLine();

                    System.out.println("Enter Main Phone:");
                    String mainPhone = sc.nextLine();

                    System.out.println("Enter City:");
                    String city = sc.nextLine();

                    System.out.println("Enter State:");
                    String state = sc.nextLine();

                    System.out.println("Enter Zipcode:");
                    String zipcode = sc.nextLine();

                    try {

                        learnerDao.updateProfile(
                                userId, username, mainPhone,
                                city, state, zipcode
                        );

                    } catch (SQLException e) {

                        System.out.println("Profile update failed: " + e.getMessage());

                    }
                }
                default -> {
                    IO.println("Invalid input");
                }
            }
        }
    }
}
