package com.example.ordersapplication;

public class OrderModel {
    private String productName;
    private String orderId;
    private String price;
    private String status;
    private int imageRes;

    public OrderModel(String productName, String orderId, String price, String status, int imageRes) {
        this.productName = productName;
        this.orderId = orderId;
        this.price = price;
        this.status = status;
        this.imageRes = imageRes;
    }

    public String getProductName() { return productName; }
    public String getOrderId() { return orderId; }
    public String getPrice() { return price; }
    public String getStatus() { return status; }
    public int getImageRes() { return imageRes; }
}
