package com.edumanage.service.impl;

import com.edumanage.dto.CourseDTO;
import com.edumanage.entity.Course;
import com.edumanage.repository.CourseRepository;
import com.edumanage.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import com.edumanage.exception.ResourceNotFoundException;

/**
 * CourseServiceImpl Implementation Class
 * 
 * This class implements the CourseService interface and provides concrete implementations
 * for all course-related business operations. It handles CRUD operations, searches,
 * filtering, and data transformations.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);

    private final CourseRepository courseRepository;

    // Constructor injection (explicit)
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * Retrieve all courses from the database
     * 
     * @return List of all CourseDTOs
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getAllCourses() {
        log.info("Fetching all courses");
        List<Course> courses = courseRepository.findAll();
        log.info("Found {} courses", courses.size());
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve a specific course by ID
     * 
     * @param id the course ID
     * @return CourseDTO if found
     * @throws ResourceNotFoundException if course not found
     */
    @Override
    @Transactional(readOnly = true)
    public CourseDTO getCourseById(Long id) {
        log.info("Fetching course with ID: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Course not found with ID: {}", id);
                    return new ResourceNotFoundException("Course not found with ID: " + id);
                });
        return convertToDTO(course);
    }

    /**
     * Create a new course record
     * 
     * @param courseDTO the course data to create
     * @return created CourseDTO with ID
     * @throws IllegalArgumentException if validation fails
     */
    @Override
    public CourseDTO createCourse(CourseDTO courseDTO) {
        log.info("Creating new course: {}", courseDTO.getCourseName());
        
        // Validate course name uniqueness
        if (courseRepository.existsByCourseName(courseDTO.getCourseName())) {
            log.error("Course name already exists: {}", courseDTO.getCourseName());
            throw new IllegalArgumentException("Course name already exists in the system");
        }

        Course course = convertToEntity(courseDTO);
        Course savedCourse = courseRepository.save(course);
        
        log.info("Course created successfully with ID: {}", savedCourse.getId());
        return convertToDTO(savedCourse);
    }

    /**
     * Update an existing course record
     * 
     * @param id the course ID to update
     * @param courseDTO the updated course data
     * @return updated CourseDTO
     * @throws ResourceNotFoundException if course not found
     * @throws IllegalArgumentException if validation fails
     */
    @Override
    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        log.info("Updating course with ID: {}", id);
        
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Course not found with ID: {}", id);
                    return new ResourceNotFoundException("Course not found with ID: " + id);
                });

        // Validate course name uniqueness (if changed)
        if (!course.getCourseName().equals(courseDTO.getCourseName()) && 
            courseRepository.existsByCourseName(courseDTO.getCourseName())) {
            log.error("Course name already exists: {}", courseDTO.getCourseName());
            throw new IllegalArgumentException("Course name already exists in the system");
        }

        // Update fields
        course.setCourseName(courseDTO.getCourseName());
        course.setDuration(courseDTO.getDuration());
        course.setFees(courseDTO.getFees());
        course.setDescription(courseDTO.getDescription());
        course.setCourseStatus(Course.CourseStatus.valueOf(courseDTO.getCourseStatus()));

        Course updatedCourse = courseRepository.save(course);
        
        log.info("Course updated successfully with ID: {}", id);
        return convertToDTO(updatedCourse);
    }

    /**
     * Delete a course record
     * 
     * @param id the course ID to delete
     * @throws ResourceNotFoundException if course not found
     */
    @Override
    public void deleteCourse(Long id) {
        log.info("Deleting course with ID: {}", id);
        
        if (!courseRepository.existsById(id)) {
            log.error("Course not found with ID: {}", id);
            throw new ResourceNotFoundException("Course not found with ID: " + id);
        }

        courseRepository.deleteById(id);
        log.info("Course deleted successfully with ID: {}", id);
    }

    /**
     * Search courses by course name
     * 
     * @param courseName the course name to search for
     * @return List of CourseDTOs matching the name
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> searchCoursesByName(String courseName) {
        log.info("Searching courses by name: {}", courseName);
        List<Course> courses = courseRepository.findByCourseNameContainingIgnoreCase(courseName);
        log.info("Found {} courses with name: {}", courses.size(), courseName);
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Search courses by description
     * 
     * @param description the description text to search for
     * @return List of CourseDTOs matching the description
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> searchCoursesByDescription(String description) {
        log.info("Searching courses by description: {}", description);
        List<Course> courses = courseRepository.findByDescriptionContainingIgnoreCase(description);
        log.info("Found {} courses with description: {}", courses.size(), description);
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public long getCourseCount() {
        return courseRepository.count();
    }

    /**
     * Get all courses by status
     * 
     * @param status the course status
     * @return List of CourseDTOs with the specified status
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getCoursesByStatus(String status) {
        log.info("Fetching courses with status: {}", status);
        Course.CourseStatus courseStatus = Course.CourseStatus.valueOf(status.toUpperCase());
        List<Course> courses = courseRepository.findByCourseStatus(courseStatus);
        log.info("Found {} courses with status: {}", courses.size(), status);
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get courses within a specific fee range
     * 
     * @param minFee the minimum fee
     * @param maxFee the maximum fee
     * @return List of CourseDTOs within the fee range
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getCoursesByFeeRange(BigDecimal minFee, BigDecimal maxFee) {
        log.info("Fetching courses with fee range: {} - {}", minFee, maxFee);
        List<Course> courses = courseRepository.findCoursesByFeeRange(minFee, maxFee);
        log.info("Found {} courses within fee range", courses.size());
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get courses with specific duration range
     * 
     * @param minDuration the minimum duration in months
     * @param maxDuration the maximum duration in months
     * @return List of CourseDTOs within the duration range
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getCoursesByDurationRange(Integer minDuration, Integer maxDuration) {
        log.info("Fetching courses with duration range: {} - {} months", minDuration, maxDuration);
        List<Course> courses = courseRepository.findCoursesByDurationRange(minDuration, maxDuration);
        log.info("Found {} courses within duration range", courses.size());
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get all active courses
     * 
     * @return List of active CourseDTOs
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getAllActiveCourses() {
        log.info("Fetching all active courses");
        List<Course> courses = courseRepository.findAllActiveCourses();
        log.info("Found {} active courses", courses.size());
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get courses sorted by fees (ascending)
     * 
     * @return List of active CourseDTOs sorted by fees
     */
    @Override
    @Transactional(readOnly = true)
    public List<CourseDTO> getCoursesOrderedByFees() {
        log.info("Fetching courses ordered by fees");
        List<Course> courses = courseRepository.findCoursesOrderedByFees();
        log.info("Found {} courses ordered by fees", courses.size());
        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Check if a course exists by course name
     * 
     * @param courseName the course name to check
     * @return true if course with the name exists
     */
    @Override
    @Transactional(readOnly = true)
    public boolean existsByCourseName(String courseName) {
        log.debug("Checking if course exists with name: {}", courseName);
        return courseRepository.existsByCourseName(courseName);
    }

    /**
     * Get total count of courses by status
     * 
     * @param status the course status
     * @return count of courses with the specified status
     */
    @Override
    @Transactional(readOnly = true)
    public long getCourseCountByStatus(String status) {
        log.debug("Getting course count for status: {}", status);
        Course.CourseStatus courseStatus = Course.CourseStatus.valueOf(status.toUpperCase());
        return courseRepository.countByCourseStatus(courseStatus);
    }

    /**
     * Get total count of all courses
     * 
     * @return total number of courses
     */
    @Override
    @Transactional(readOnly = true)
    public long getTotalCourseCount() {
        log.debug("Getting total course count");
        return courseRepository.count();
    }

    /**
     * Get average course fee
     * 
     * @return average fee of all active courses
     */
    @Override
    @Transactional(readOnly = true)
    public BigDecimal getAverageCourseFee() {
        log.debug("Calculating average course fee");
        List<Course> courses = courseRepository.findAllActiveCourses();
        
        if (courses.isEmpty()) {
            log.warn("No active courses found to calculate average fee");
            return BigDecimal.ZERO;
        }

        BigDecimal totalFee = courses.stream()
                .map(Course::getFees)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal averageFee = totalFee.divide(BigDecimal.valueOf(courses.size()), BigDecimal.ROUND_HALF_UP);
        log.debug("Average course fee calculated: {}", averageFee);
        return averageFee;
    }

    /**
     * Convert Course entity to CourseDTO
     * 
     * @param course the Course entity
     * @return CourseDTO
     */
    private CourseDTO convertToDTO(Course course) {
        return CourseDTO.builder()
                .id(course.getId())
                .courseName(course.getCourseName())
                .duration(course.getDuration())
                .fees(course.getFees())
                .description(course.getDescription())
                .courseStatus(course.getCourseStatus() != null ? course.getCourseStatus().toString() : null)
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }

    /**
     * Convert CourseDTO to Course entity
     * 
     * @param courseDTO the CourseDTO
     * @return Course entity
     */
    private Course convertToEntity(CourseDTO courseDTO) {
        return Course.builder()
                .courseName(courseDTO.getCourseName())
                .duration(courseDTO.getDuration())
                .fees(courseDTO.getFees())
                .description(courseDTO.getDescription())
                .courseStatus(courseDTO.getCourseStatus() != null ? Course.CourseStatus.valueOf(courseDTO.getCourseStatus()) 
                        : Course.CourseStatus.ACTIVE)
                .build();
    }
}
