package dto;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * This class represents an enrolled course for a user, containing information about the enrollment, course details, and progress.
 * Field scope will scale up in the future when we need to add more features like course reviews, certificates, etc.
 * @author Kim Ngan
 */
public class EnrolledCourse {

    private String enrollmentID;
    private String userID;
    private String courseID;
    private LocalDate enrollmentDate;
    private Double progressPercent;
    private Boolean isCompleted;
    private LocalDateTime completedAt;
    private String instructorID;
    private String categoryID;
    private String title;
    private String description;
    private Double price;
    private String thumbnailURL;
    private String status;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public EnrolledCourse(String enrollmentID, String userID, String courseID, LocalDate enrollmentDate, Double progressPercent, Boolean isCompleted, LocalDateTime completedAt, String instructorID, String categoryID, String title, String description, Double price, String thumbnailURL, String status, LocalDate createdAt, LocalDate updatedAt) {
        this.enrollmentID = enrollmentID;
        this.userID = userID;
        this.courseID = courseID;
        this.enrollmentDate = enrollmentDate;
        this.progressPercent = progressPercent;
        this.isCompleted = isCompleted;
        this.completedAt = completedAt;
        this.instructorID = instructorID;
        this.categoryID = categoryID;
        this.title = title;
        this.description = description;
        this.price = price;
        this.thumbnailURL = thumbnailURL;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public EnrolledCourse() {
    }

    public String getEnrollmentID() {
        return enrollmentID;
    }

    public void setEnrollmentID(String enrollmentID) {
        this.enrollmentID = enrollmentID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getCourseID() {
        return courseID;
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Double getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(Double progressPercent) {
        this.progressPercent = progressPercent;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public String getInstructorID() {
        return instructorID;
    }

    public void setInstructorID(String instructorID) {
        this.instructorID = instructorID;
    }

    public String getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(String categoryID) {
        this.categoryID = categoryID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getThumbnailURL() {
        return thumbnailURL;
    }

    public void setThumbnailURL(String thumbnailURL) {
        this.thumbnailURL = thumbnailURL;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }
}
