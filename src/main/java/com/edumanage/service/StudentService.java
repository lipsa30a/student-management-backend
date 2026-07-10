package com.edumanage.service;

import com.edumanage.dto.StudentDTO;
import java.util.List;

/**
 * StudentService Interface
 * 
 * This interface defines the business logic contract for student-related operations.
 * It abstracts the business rules and data operations required for student management.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
public interface StudentService {

    /**
     * Retrieve all students from the database
     * 
     * @return List of all StudentDTOs
     */
    List<StudentDTO> getAllStudents();

    /**
     * Retrieve a specific student by ID
     * 
     * @param id the student ID
     * @return StudentDTO if found
     * @throws com.edumanage.exception.ResourceNotFoundException if student not found
     */
    StudentDTO getStudentById(Long id);

    /**
     * Create a new student record
     * 
     * @param studentDTO the student data to create
     * @return created StudentDTO with ID
     * @throws IllegalArgumentException if validation fails
     */
    StudentDTO createStudent(StudentDTO studentDTO);

    /**
     * Update an existing student record
     * 
     * @param id the student ID to update
     * @param studentDTO the updated student data
     * @return updated StudentDTO
     * @throws com.edumanage.exception.ResourceNotFoundException if student not found
     * @throws IllegalArgumentException if validation fails
     */
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);

    /**
     * Delete a student record
     * 
     * @param id the student ID to delete
     * @throws com.edumanage.exception.ResourceNotFoundException if student not found
     */
    void deleteStudent(Long id);

    /**
     * Search students by name (first name or last name)
     * 
     * @param name the name to search for
     * @return List of StudentDTOs matching the name
     */
    List<StudentDTO> searchStudentsByName(String name);

    /**
     * Get all students by course
     * 
     * @param course the course name
     * @return List of StudentDTOs enrolled in the course
     */
    List<StudentDTO> getStudentsByCourse(String course);

    /**
     * Get all students by status
     * 
     * @param status the student status
     * @return List of StudentDTOs with the specified status
     */
    List<StudentDTO> getStudentsByStatus(String status);

    /**
     * Get students by course and status
     * 
     * @param course the course name
     * @param status the student status
     * @return List of StudentDTOs matching both criteria
     */
    List<StudentDTO> getStudentsByCourseAndStatus(String course, String status);

    /**
     * Check if student exists by email
     * 
     * @param email the email to check
     * @return true if student with email exists
     */
    boolean existsByEmail(String email);

    /**
     * Check if student exists by phone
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
    long getStudentCountByStatus(String status);

    /**
     * Get total count of students enrolled in a course
     * 
     * @param course the course name
     * @return count of students enrolled in the course
     */
    long getStudentCountByCourse(String course);

    /**
     * Get total count of all students
     * 
     * @return total number of students
     */
    long getTotalStudentCount();
   

    Long getStudentCount();

    Long getActiveStudentCount();

    Long getGraduatedStudentCount();

    }

