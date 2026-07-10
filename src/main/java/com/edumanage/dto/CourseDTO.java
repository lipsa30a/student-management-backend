package com.edumanage.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * CourseDTO (Data Transfer Object)
 */
public class CourseDTO {

    private Long id;

    @NotBlank(message = "Course name is required")
    @Size(min = 3, max = 150, message = "Course name must be between 3 and 150 characters")
    private String courseName;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    @Max(value = 60, message = "Duration cannot exceed 60 months")
    private Integer duration;

    @NotNull(message = "Fees are required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Fees must be greater than 0")
    @DecimalMax(value = "999999.99", message = "Fees cannot exceed 999999.99")
    private BigDecimal fees;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private String courseStatus;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;

    public CourseDTO() {}

    public CourseDTO(Long id, String courseName, Integer duration, BigDecimal fees, String description, String courseStatus, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.courseName = courseName;
        this.duration = duration;
        this.fees = fees;
        this.description = description;
        this.courseStatus = courseStatus;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public java.math.BigDecimal getFees() { return fees; }
    public void setFees(java.math.BigDecimal fees) { this.fees = fees; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCourseStatus() { return courseStatus; }
    public void setCourseStatus(String courseStatus) { this.courseStatus = courseStatus; }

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
        private String courseStatus;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder courseName(String courseName) { this.courseName = courseName; return this; }
        public Builder duration(Integer duration) { this.duration = duration; return this; }
        public Builder fees(BigDecimal fees) { this.fees = fees; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder courseStatus(String courseStatus) { this.courseStatus = courseStatus; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public CourseDTO build() {
            return new CourseDTO(id, courseName, duration, fees, description, courseStatus, createdAt, updatedAt);
        }
    }

    @Override
    public boolean equals(Object o) { if (this == o) return true; if (o == null || getClass() != o.getClass()) return false; CourseDTO that = (CourseDTO) o; return Objects.equals(id, that.id); }

    @Override
    public int hashCode() { return Objects.hash(id); }

}
