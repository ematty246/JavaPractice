package com.exercise1;

public class Product {
    int productId;
    String productName;
    int quantity;
    int price;

    public Product(int productId, String productName, int quantity, int price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public void setproductId(int productId) {
        this.productId = productId;
    }

    public int getproductId() {
        return productId;
    }

    public void setproductName(String productName) {
        this.productName = productName;
    }

    public String getproductName() {
        return productName;
    }

    public void setquantity(int quantity) {
        this.quantity = quantity;
    }

    public int getquantity() {
        return quantity;
    }

    public void setprice(int price) {
        this.price = price;
    }

    public int getprice() {
        return price;
    }

}
