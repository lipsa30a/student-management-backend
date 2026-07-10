package com.edumanage.repository;

import com.edumanage.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * CourseRepository Interface
 * 
 * This repository provides database access operations for the Course entity.
 * It extends JpaRepository to inherit all CRUD operations and provides custom
 * query methods for specific business requirements.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /**
     * Find a course by course name
     * 
     * @param courseName the course name to search for
     * @return Optional containing the course if found
     */
    Optional<Course> findByCourseName(String courseName);

    /**
     * Find all courses by status
     * 
     * @param courseStatus the course status to search for
     * @return List of courses with the specified status
     */
    List<Course> findByCourseStatus(Course.CourseStatus courseStatus);

    /**
     * Search courses by course name (case-insensitive)
     * 
     * @param courseName the course name to search for
     * @return List of courses matching the name
     */
    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    /**
     * Search courses by description (case-insensitive)
     * 
     * @param description the description text to search for
     * @return List of courses matching the description
     */
    List<Course> findByDescriptionContainingIgnoreCase(String description);

    /**
     * Find courses within a specific fee range
     * 
     * @param minFee the minimum fee
     * @param maxFee the maximum fee
     * @return List of courses within the fee range
     */
    @Query("SELECT c FROM Course c WHERE c.fees BETWEEN :minFee AND :maxFee")
    List<Course> findCoursesByFeeRange(@Param("minFee") BigDecimal minFee, @Param("maxFee") BigDecimal maxFee);

    /**
     * Find courses with specific duration range
     * 
     * @param minDuration the minimum duration in months
     * @param maxDuration the maximum duration in months
     * @return List of courses within the duration range
     */
    @Query("SELECT c FROM Course c WHERE c.duration BETWEEN :minDuration AND :maxDuration")
    List<Course> findCoursesByDurationRange(@Param("minDuration") Integer minDuration, 
                                            @Param("maxDuration") Integer maxDuration);

    /**
     * Find courses with status and minimum fee
     * 
     * @param courseStatus the course status
     * @param minFee the minimum fee
     * @return List of active courses above minimum fee
     */
    @Query("SELECT c FROM Course c WHERE c.courseStatus = :status AND c.fees >= :minFee " +
           "ORDER BY c.courseName ASC")
    List<Course> findActiveCoursesAbovePrice(@Param("status") Course.CourseStatus courseStatus, 
                                              @Param("minFee") BigDecimal minFee);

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
     * @param courseStatus the course status
     * @return count of courses with the specified status
     */
    long countByCourseStatus(Course.CourseStatus courseStatus);

    /**
     * Get all active courses sorted by name
     * 
     * @return List of active courses sorted alphabetically
     */
    @Query("SELECT c FROM Course c WHERE c.courseStatus = 'ACTIVE' ORDER BY c.courseName ASC")
    List<Course> findAllActiveCourses();

    /**
     * Get courses ordered by fees (ascending)
     * 
     * @return List of courses sorted by fees
     */
    @Query("SELECT c FROM Course c WHERE c.courseStatus = 'ACTIVE' ORDER BY c.fees ASC")
    List<Course> findCoursesOrderedByFees();
}
