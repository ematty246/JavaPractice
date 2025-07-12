package com.exercise2;

import java.util.Arrays;
import java.util.Comparator;

public class ProductSearch {
    public static Product linearSearch(Product[] products, String productName) {
        for (Product product : products) {
            if (product.productName.equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }

    public static Product binarySearch(Product[] products, String productName) {
        int left = 0;
        int right = products.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int result = products[mid].productName.compareToIgnoreCase(productName);

            if (result == 0) {
                return products[mid];
            } else if (result < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Product[] products = {
                new Product(1, "Laptop", "Electronics"),
                new Product(2, "Shirt", "Clothing"),
                new Product(3, "Phone", "Electronics"),
                new Product(4, "Shoes", "Footwear")
        };
        Arrays.sort(products, Comparator.comparing(p -> p.productName.toLowerCase()));
        Product found1 = linearSearch(products, "Phone");
        if (found1 != null) {
            System.out.println("Linear Search Found: " + found1.productName);
        } else {
            System.out.println("Product not found using Linear Search.");
        }

        Product found2 = binarySearch(products, "Phone");
        if (found2 != null) {
            System.out.println("Binary Search Found: " + found2.productName);
        } else {
            System.out.println("Product not found using Binary Search.");
        }
    }
}
