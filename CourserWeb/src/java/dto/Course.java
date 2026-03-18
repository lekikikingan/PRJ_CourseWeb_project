/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.sql.Date;

/**
 *
 * @author Windows
 */
public class Course {
    /*[InstructorID]
      ,[CategoryID]
      ,[Title]
      ,[Description]
      ,[Price]
      ,[ThumbnailURL]
      ,[Status]
      ,[CreatedAt]
      ,[UpdatedAt]
*/
    private Integer courseID;
    private Integer instructorID;
    private Integer categoryID;
    private String title;
    private String description;
    private Double price;
    private Date createdAt;
    private Date updateAt;
    private String status;
    private String thumbnailUrl;

    public Course(Integer courseID,Integer instructorID, Integer categoryID, String title, String description, Double price, Date createdAt, Date updateAt, String status, String thumbnailUrl) {
        this.courseID = courseID;
        this.instructorID = instructorID;
        this.categoryID = categoryID;
        this.title = title;
        this.description = description;
        this.price = price;
        this.createdAt = createdAt;
        this.updateAt = updateAt;
        this.status = status;
        this.thumbnailUrl = thumbnailUrl;
    }
    public Course(){

    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public Integer getCourseID() {
        return courseID;
    }

    public void setCourseID(Integer courseID) {
        this.courseID = courseID;
    }
       

    public Integer getInstructorID() {
        return instructorID;
    }

    public void setInstructorID(Integer instructorID) {
        this.instructorID = instructorID;
    }

    public Integer getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(Integer categoryID) {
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

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Date updateAt) {
        this.updateAt = updateAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
    
}
