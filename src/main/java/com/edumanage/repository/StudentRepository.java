package com.edumanage.repository;

import com.edumanage.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * StudentRepository Interface
 * 
 * This repository provides database access operations for the Student entity.
 * It extends JpaRepository to inherit all CRUD operations and provides custom
 * query methods for specific business requirements.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find a student by email address
     * 
     * @param email the email to search for
     * @return Optional containing the student if found
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find a student by phone number
     * 
     * @param phone the phone number to search for
     * @return Optional containing the student if found
     */
    Optional<Student> findByPhone(String phone);

    /**
     * Find all students by course name
     * 
     * @param course the course name to search for
     * @return List of students enrolled in the course
     */
    List<Student> findByCourse(String course);

    /**
     * Find all students by status
     * 
     * @param status the student status to search for
     * @return List of students with the specified status
     */
    List<Student> findByStatus(Student.StudentStatus status);

    /**
     * Search students by first name (case-insensitive)
     * 
     * @param firstName the first name to search for
     * @return List of students matching the first name
     */
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    /**
     * Search students by last name (case-insensitive)
     * 
     * @param lastName the last name to search for
     * @return List of students matching the last name
     */
    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    /**
     * Search students by first name OR last name (case-insensitive)
     * 
     * @param firstName the first name to search for
     * @param lastName the last name to search for
     * @return List of students matching either first or last name
     */
    @Query("SELECT s FROM Student s WHERE LOWER(s.firstName) LIKE LOWER(CONCAT('%', :name, '%')) " +
           "OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> searchByName(@Param("name") String name);

    /**
     * Find all students by course and status
     * 
     * @param course the course name
     * @param status the student status
     * @return List of students matching both criteria
     */
    List<Student> findByCourseAndStatus(String course, Student.StudentStatus status);

    /**
     * Check if a student exists by email
     * 
     * @param email the email to check
     * @return true if student with email exists
     */
    boolean existsByEmail(String email);

    /**
     * Check if a student exists by phone
     * 
     * @param phone the phone to check
     * @return true if student with phone exists
     */
    boolean existsByPhone(String phone);

    /**
     * Get total count of students by status
     * 
     * @param status the student status
     * @return count of students with the specified status
     */
    long countByStatus(Student.StudentStatus status);

    /**
     * Get total count of students by course
     * 
     * @param course the course name
     * @return count of students enrolled in the course
     */
    long countByCourse(String course);
}
