package dto;

public class OrderDetail {
    /*
    SELECT TOP (1000) [OrderDetailID]
      ,[OrderID]
      ,[CourseID]
      ,[PriceAtPurchase]
  FROM [CourseWebDB].[dbo].[OrderDetails]
     */
    private int orderDetailID;
    private int orderID;
    private int courseID;
    private double priceAtPurchase;

    public OrderDetail() {
    }

    public OrderDetail(int orderDetailID, int orderID, int courseID, double priceAtPurchase) {
        this.orderDetailID = orderDetailID;
        this.orderID = orderID;
        this.courseID = courseID;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getOrderDetailID() {
        return orderDetailID;
    }

    public void setOrderDetailID(int orderDetailID) {
        this.orderDetailID = orderDetailID;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }

    public void setPriceAtPurchase(double priceAtPurchase) {
        this.priceAtPurchase = priceAtPurchase;
    }
}
