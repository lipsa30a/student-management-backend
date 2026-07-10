package com.edumanage.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Course Entity Class
 * 
 * This entity represents a course offering in the educational management system.
 * It contains course details including name, duration, fees, and description.
 * 
 * @author EduManage System
 * @version 1.0
 * @since 2026-07-07
 */
@Entity
@Table(name = "courses", indexes = {
    @Index(name = "idx_course_name", columnList = "course_name", unique = true),
    @Index(name = "idx_course_status", columnList = "course_status")
})
public class Course {

    /**
     * Unique identifier for the course
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * Name of the course (unique)
     */
    @Column(name = "course_name", nullable = false, unique = true, length = 150)
    @NotBlank(message = "Course name is required")
    @Size(min = 3, max = 150, message = "Course name must be between 3 and 150 characters")
    private String courseName;

    /**
     * Duration of the course in months
     */
    @Column(name = "duration", nullable = false)
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    @Max(value = 60, message = "Duration cannot exceed 60 months")
    private Integer duration;

    /**
     * Course fees in decimal format (supports currency with cents)
     */
    @Column(name = "fees", nullable = false, columnDefinition = "DECIMAL(10, 2)")
    @NotNull(message = "Fees are required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Fees must be greater than 0")
    @DecimalMax(value = "999999.99", message = "Fees cannot exceed 999999.99")
    private BigDecimal fees;

    /**
     * Detailed description of the course content and objectives
     */
    @Column(name = "description", columnDefinition = "TEXT")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    /**
     * Status of the course (ACTIVE, INACTIVE, ARCHIVED)
     */
    @Column(name = "course_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private CourseStatus courseStatus;

    /**
     * Timestamp when the course record was created
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Timestamp when the course record was last updated
     */
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Pre-persist method to set creation timestamp and default status
     */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (courseStatus == null) {
            courseStatus = CourseStatus.ACTIVE;
        }
    }

    /**
     * Pre-update method to set update timestamp
     */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Enum for CourseStatus
     */
    public enum CourseStatus {
        ACTIVE, INACTIVE, ARCHIVED
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public BigDecimal getFees() { return fees; }
    public void setFees(BigDecimal fees) { this.fees = fees; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public CourseStatus getCourseStatus() { return courseStatus; }
    public void setCourseStatus(CourseStatus courseStatus) { this.courseStatus = courseStatus; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // Manual builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String courseName;
        private Integer duration;
        private BigDecimal fees;
        private String description;
        private CourseStatus courseStatus;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder courseName(String courseName) { this.courseName = courseName; return this; }
        public Builder duration(Integer duration) { this.duration = duration; return this; }
        public Builder fees(BigDecimal fees) { this.fees = fees; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder courseStatus(CourseStatus courseStatus) { this.courseStatus = courseStatus; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public Course build() {
            Course c = new Course();
            c.id = this.id;
            c.courseName = this.courseName;
            c.duration = this.duration;
            c.fees = this.fees;
            c.description = this.description;
            c.courseStatus = this.courseStatus;
            c.createdAt = this.createdAt;
            c.updatedAt = this.updatedAt;
            return c;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
