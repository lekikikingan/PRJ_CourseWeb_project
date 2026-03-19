package dto;

public class Order {
    /*
    SELECT TOP (1000) [OrderID]
      ,[UserID]
      ,[TotalAmount]
      ,[Currency]
      ,[Status]
      ,[CreatedAt]
  FROM [CourseWebDB].[dbo].[Orders]
     */
    private int orderID;
    private int userID;
    private double totalAmount;
    private String currency;
    private String status;
    private String createdAt;

    public Order() {
    }

    public Order(int orderID, int userID, double totalAmount, String currency, String status, String createdAt) {
        this.orderID = orderID;
        this.userID = userID;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
