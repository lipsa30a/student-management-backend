package com.edumanage.service.impl;

import com.edumanage.dto.StudentDTO;
import com.edumanage.entity.Student;
import com.edumanage.repository.StudentRepository;
import com.edumanage.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import com.edumanage.exception.ResourceNotFoundException;

/**
 * StudentServiceImpl Implementation Class
 * 
 * This class implements the StudentService interface and provides concrete implementations
 * for all student-related business operations. It handles CRUD operations, searches,
 * validations, and data transformations.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Retrieve all students from the database
     * 
     * @return List of all StudentDTOs
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getAllStudents() {
        log.info("Fetching all students");
        List<Student> students = studentRepository.findAll();
        log.info("Found {} students", students.size());
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve a specific student by ID
     * 
     * @param id the student ID
     * @return StudentDTO if found
     * @throws ResourceNotFoundException if student not found
     */
    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        log.info("Fetching student with ID: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with ID: {}", id);
                    return new ResourceNotFoundException("Student not found with ID: " + id);
                });
        return convertToDTO(student);
    }

    /**
     * Create a new student record
     * 
     * @param studentDTO the student data to create
     * @return created StudentDTO with ID
     * @throws IllegalArgumentException if validation fails
     */
    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        log.info("Creating new student: {}", studentDTO.getEmail());
        
        // Validate email uniqueness
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            log.error("Email already exists: {}", studentDTO.getEmail());
            throw new IllegalArgumentException("Email already exists in the system");
        }
        
        // Validate phone uniqueness
        if (studentRepository.existsByPhone(studentDTO.getPhone())) {
            log.error("Phone already exists: {}", studentDTO.getPhone());
            throw new IllegalArgumentException("Phone number already exists in the system");
        }

        Student student = convertToEntity(studentDTO);
        Student savedStudent = studentRepository.save(student);
        
        log.info("Student created successfully with ID: {}", savedStudent.getId());
        return convertToDTO(savedStudent);
    }

    /**
     * Update an existing student record
     * 
     * @param id the student ID to update
     * @param studentDTO the updated student data
     * @return updated StudentDTO
     * @throws ResourceNotFoundException if student not found
     * @throws IllegalArgumentException if validation fails
     */
    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        log.info("Updating student with ID: {}", id);
        
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with ID: {}", id);
                    return new ResourceNotFoundException("Student not found with ID: " + id);
                });

        // Validate email uniqueness (if changed)
        if (!student.getEmail().equals(studentDTO.getEmail()) && 
            studentRepository.existsByEmail(studentDTO.getEmail())) {
            log.error("Email already exists: {}", studentDTO.getEmail());
            throw new IllegalArgumentException("Email already exists in the system");
        }

        // Validate phone uniqueness (if changed)
        if (!student.getPhone().equals(studentDTO.getPhone()) && 
            studentRepository.existsByPhone(studentDTO.getPhone())) {
            log.error("Phone already exists: {}", studentDTO.getPhone());
            throw new IllegalArgumentException("Phone number already exists in the system");
        }

        // Update fields
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setEmail(studentDTO.getEmail());
        student.setPhone(studentDTO.getPhone());
        student.setGender(Student.Gender.valueOf(studentDTO.getGender()));
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setAddress(studentDTO.getAddress());
        student.setCourse(studentDTO.getCourse());
        student.setStatus(Student.StudentStatus.valueOf(studentDTO.getStatus()));

        Student updatedStudent = studentRepository.save(student);
        
        log.info("Student updated successfully with ID: {}", id);
        return convertToDTO(updatedStudent);
    }

    /**
     * Delete a student record
     * 
     * @param id the student ID to delete
     * @throws ResourceNotFoundException if student not found
     */
    @Override
    public void deleteStudent(Long id) {
        log.info("Deleting student with ID: {}", id);
        
        if (!studentRepository.existsById(id)) {
            log.error("Student not found with ID: {}", id);
            throw new ResourceNotFoundException("Student not found with ID: " + id);
        }

        studentRepository.deleteById(id);
        log.info("Student deleted successfully with ID: {}", id);
    }

    /**
     * Search students by name (first name or last name)
     * 
     * @param name the name to search for
     * @return List of StudentDTOs matching the name
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> searchStudentsByName(String name) {
        log.info("Searching students by name: {}", name);
        List<Student> students = studentRepository.searchByName(name);
        log.info("Found {} students with name: {}", students.size(), name);
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get all students by course
     * 
     * @param course the course name
     * @return List of StudentDTOs enrolled in the course
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByCourse(String course) {
        log.info("Fetching students for course: {}", course);
        List<Student> students = studentRepository.findByCourse(course);
        log.info("Found {} students in course: {}", students.size(), course);
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get all students by status
     * 
     * @param status the student status
     * @return List of StudentDTOs with the specified status
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByStatus(String status) {
        log.info("Fetching students with status: {}", status);
        Student.StudentStatus studentStatus = Student.StudentStatus.valueOf(status.toUpperCase());
        List<Student> students = studentRepository.findByStatus(studentStatus);
        log.info("Found {} students with status: {}", students.size(), status);
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get students by course and status
     * 
     * @param course the course name
     * @param status the student status
     * @return List of StudentDTOs matching both criteria
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByCourseAndStatus(String course, String status) {
        log.info("Fetching students for course: {} with status: {}", course, status);
        Student.StudentStatus studentStatus = Student.StudentStatus.valueOf(status.toUpperCase());
        List<Student> students = studentRepository.findByCourseAndStatus(course, studentStatus);
        log.info("Found {} students for course: {} with status: {}", students.size(), course, status);
        return students.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Check if student exists by email
     * 
     * @param email the email to check
     * @return true if student with email exists
     */
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        log.debug("Checking if student exists with email: {}", email);
        return studentRepository.existsByEmail(email);
    }

    /**
     * Check if student exists by phone
     * 
     * @param phone the phone to check
     * @return true if student with phone exists
     */
    @Override
    @Transactional(readOnly = true)
    public boolean existsByPhone(String phone) {
        log.debug("Checking if student exists with phone: {}", phone);
        return studentRepository.existsByPhone(phone);
    }

    /**
     * Get total count of students by status
     * 
     * @param status the student status
     * @return count of students with the specified status
     */
    @Override
    @Transactional(readOnly = true)
    public long getStudentCountByStatus(String status) {
        log.debug("Getting student count for status: {}", status);
        Student.StudentStatus studentStatus = Student.StudentStatus.valueOf(status.toUpperCase());
        return studentRepository.countByStatus(studentStatus);
    }

    /**
     * Get total count of students enrolled in a course
     * 
     * @param course the course name
     * @return count of students enrolled in the course
     */
    @Override
    @Transactional(readOnly = true)
    public long getStudentCountByCourse(String course) {
        log.debug("Getting student count for course: {}", course);
        return studentRepository.countByCourse(course);
    }

    /**
     * Get total count of all students
     * 
     * @return total number of students
     */
    @Override
    @Transactional(readOnly = true)
    public long getTotalStudentCount() {
        log.debug("Getting total student count");
        return studentRepository.count();
    }
    @Override
    @Transactional(readOnly = true)
    public Long getStudentCount() {
        return studentRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Long getActiveStudentCount() {
        return studentRepository.countByStatus(Student.StudentStatus.ACTIVE);
    }

    @Override
    @Transactional(readOnly = true)
    public Long getGraduatedStudentCount() {
        return studentRepository.countByStatus(Student.StudentStatus.GRADUATED);
    }
    /**
     * Convert Student entity to StudentDTO
     * 
     * @param student the Student entity
     * @return StudentDTO
     */
    private StudentDTO convertToDTO(Student student) {
        return StudentDTO.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .gender(student.getGender() != null ? student.getGender().toString() : null)
                .dateOfBirth(student.getDateOfBirth())
                .address(student.getAddress())
                .course(student.getCourse())
                .status(student.getStatus() != null ? student.getStatus().toString() : null)
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }

    /**
     * Convert StudentDTO to Student entity
     * 
     * @param studentDTO the StudentDTO
     * @return Student entity
     */
    private Student convertToEntity(StudentDTO studentDTO) {
        return Student.builder()
                .firstName(studentDTO.getFirstName())
                .lastName(studentDTO.getLastName())
                .email(studentDTO.getEmail())
                .phone(studentDTO.getPhone())
                .gender(studentDTO.getGender() != null ? Student.Gender.valueOf(studentDTO.getGender()) : null)
                .dateOfBirth(studentDTO.getDateOfBirth())
                .address(studentDTO.getAddress())
                .course(studentDTO.getCourse())
                .status(studentDTO.getStatus() != null ? Student.StudentStatus.valueOf(studentDTO.getStatus()) 
                        : Student.StudentStatus.ACTIVE)
                .build();
    }
}
