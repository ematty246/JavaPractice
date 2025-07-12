package com.exercise1;

import java.util.HashMap;

public class InventoryManagement {
    HashMap<Integer, Product> hashMap = new HashMap<>();

    void addproduct(Product product) {
        hashMap.put(product.getproductId(), product);
    }

    void updateproduct(int id, String name, int quantity, int price) {
        Product p = hashMap.get(id);
        if (p != null) {
            p.setproductName(name);
            p.setquantity(quantity);
            p.setprice(price);
        } else {
            System.out.println("Product not found");
        }
    }

    void displayallproducts(int id) {
        Product p1 = hashMap.get(id);
        if (p1 != null) {
            System.out.println("Product ID: " + p1.getproductId());
            System.out.println("Product Name: " + p1.getproductName());
            System.out.println("Quantity: " + p1.getquantity());
            System.out.println("Price: " + p1.getprice());
        } else {
            System.out.println("Product not found.");
        }
    }

    void deleteproduct(int id) {
        hashMap.remove(id);
    }

    public static void main(String[] args) {
        InventoryManagement inventory = new InventoryManagement();

        Product o = new Product(1, "Laptop", 10, 50000);
        inventory.addproduct(o);
        inventory.displayallproducts(1);

        inventory.updateproduct(1, "Gaming Laptop", 5, 75000);
        inventory.displayallproducts(1);

        inventory.deleteproduct(1);
        inventory.displayallproducts(1);

    }
}
