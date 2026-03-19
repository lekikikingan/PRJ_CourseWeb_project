package dto;

public class CourseRegistration {
    /*
    c.CourseID,
    c.CourseName,
    c.Thumbnail,
    o.OrderDate,
    o.Status,
    od.Price
     */
    private int courseID;
    private int orderID;
    private String title;
    private String thumbnailUrl;
    private String orderDate;
    private String status;
    private double price;

    public CourseRegistration() {
    }

    public CourseRegistration(int courseID, int orderID, String title, String thumbnailUrl, String orderDate, String status, double price) {
        this.courseID = courseID;
        this.orderID = orderID;
        this.title = title;
        this.thumbnailUrl = thumbnailUrl;
        this.orderDate = orderDate;
        this.status = status;
        this.price = price;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
