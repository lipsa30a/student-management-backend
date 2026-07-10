package com.edumanage.service;

import com.edumanage.dto.CourseDTO;
import java.math.BigDecimal;
import java.util.List;

/**
 * CourseService Interface
 * 
 * This interface defines the business logic contract for course-related operations.
 * It abstracts the business rules and data operations required for course management.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
public interface CourseService {

    /**
     * Retrieve all courses from the database
     * 
     * @return List of all CourseDTOs
     */
    List<CourseDTO> getAllCourses();

    /**
     * Retrieve a specific course by ID
     * 
     * @param id the course ID
     * @return CourseDTO if found
     * @throws com.edumanage.exception.ResourceNotFoundException if course not found
     */
    CourseDTO getCourseById(Long id);

    /**
     * Create a new course record
     * 
     * @param courseDTO the course data to create
     * @return created CourseDTO with ID
     * @throws IllegalArgumentException if validation fails
     */
    CourseDTO createCourse(CourseDTO courseDTO);

    /**
     * Update an existing course record
     * 
     * @param id the course ID to update
     * @param courseDTO the updated course data
     * @return updated CourseDTO
     * @throws com.edumanage.exception.ResourceNotFoundException if course not found
     * @throws IllegalArgumentException if validation fails
     */
    CourseDTO updateCourse(Long id, CourseDTO courseDTO);

    /**
     * Delete a course record
     * 
     * @param id the course ID to delete
     * @throws com.edumanage.exception.ResourceNotFoundException if course not found
     */
    void deleteCourse(Long id);

    /**
     * Search courses by course name
     * 
     * @param courseName the course name to search for
     * @return List of CourseDTOs matching the name
     */
    List<CourseDTO> searchCoursesByName(String courseName);

    /**
     * Search courses by description
     * 
     * @param description the description text to search for
     * @return List of CourseDTOs matching the description
     */
    List<CourseDTO> searchCoursesByDescription(String description);

    /**
     * Get all courses by status
     * 
     * @param status the course status
     * @return List of CourseDTOs with the specified status
     */
    List<CourseDTO> getCoursesByStatus(String status);

    /**
     * Get courses within a specific fee range
     * 
     * @param minFee the minimum fee
     * @param maxFee the maximum fee
     * @return List of CourseDTOs within the fee range
     */
    List<CourseDTO> getCoursesByFeeRange(BigDecimal minFee, BigDecimal maxFee);

    /**
     * Get courses with specific duration range
     * 
     * @param minDuration the minimum duration in months
     * @param maxDuration the maximum duration in months
     * @return List of CourseDTOs within the duration range
     */
    List<CourseDTO> getCoursesByDurationRange(Integer minDuration, Integer maxDuration);

    /**
     * Get all active courses
     * 
     * @return List of active CourseDTOs
     */
    List<CourseDTO> getAllActiveCourses();

    /**
     * Get courses sorted by fees (ascending)
     * 
     * @return List of active CourseDTOs sorted by fees
     */
    List<CourseDTO> getCoursesOrderedByFees();

    /**
     * Check if a course exists by course name
     * 
     * @param courseName the course name to check
     * @return true if course with the name exists
     */
    boolean existsByCourseName(String courseName);

    /**
     * Get total count of courses by status
     * 
     * @param status the course status
     * @return count of courses with the specified status
     */
    long getCourseCountByStatus(String status);

    /**
     * Get total count of all courses
     * 
     * @return total number of courses
     */
    long getTotalCourseCount();
    long getCourseCount();
    /**
     * Get average course fee
     * 
     * @return average fee of all active courses
     */
    BigDecimal getAverageCourseFee();
}
