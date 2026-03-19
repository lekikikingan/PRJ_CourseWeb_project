package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Enrollment {
    /*
    SELECT TOP (1000) [EnrollmentID]
      ,[UserID]
      ,[CourseID]
      ,[EnrollmentDate]
      ,[ProgressPercent]
      ,[IsCompleted]
      ,[CompletedAt]
  FROM [CourseWebDB].[dbo].[Enrollments]
     */
    private int enrollmentID;
    private int userID;
    private int courseID;
    private LocalDate enrollmentDate;
    private double progressPercent;
    private int isCompleted;
    private LocalDateTime completedAt;

    public Enrollment() {
    }

    public Enrollment(int enrollmentID, int userID, int courseID, LocalDate enrollmentDate, double progressPercent, int isCompleted, LocalDateTime completedAt) {
        this.enrollmentID = enrollmentID;
        this.userID = userID;
        this.courseID = courseID;
        this.enrollmentDate = enrollmentDate;
        this.progressPercent = progressPercent;
        this.isCompleted = isCompleted;
        this.completedAt = completedAt;
    }

    public int getEnrollmentID() {
        return enrollmentID;
    }

    public void setEnrollmentID(int enrollmentID) {
        this.enrollmentID = enrollmentID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public double getProgressPercent() {
        return progressPercent;
    }

    public void setProgressPercent(double progressPercent) {
        this.progressPercent = progressPercent;
    }

    public int getIsCompleted() {
        return isCompleted;
    }

    public void setIsCompleted(int isCompleted) {
        this.isCompleted = isCompleted;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
}
