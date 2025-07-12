package com.exercise3;

class Order {
    int orderId;
    String customerName;
    double totalPrice;

    public Order(int orderId, String customerName, double totalPrice) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.totalPrice = totalPrice;
    }

    public void print() {
        System.out.println("OrderID: " + orderId + ", Customer: " + customerName + ", Total: $" + totalPrice);
    }
}

public class OrderSortDemo {

    public static void bubbleSort(Order[] orders) {
        int n = orders.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (orders[j].totalPrice > orders[j + 1].totalPrice) {
                    // Swap
                    Order temp = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = temp;
                }
            }
        }
    }

    public static void quickSort(Order[] orders, int low, int high) {
        if (low < high) {
            int pi = partition(orders, low, high);
            quickSort(orders, low, pi - 1);
            quickSort(orders, pi + 1, high);
        }
    }

    public static int partition(Order[] orders, int low, int high) {
        double pivot = orders[high].totalPrice;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (orders[j].totalPrice < pivot) {
                i++;

                Order temp = orders[i];
                orders[i] = orders[j];
                orders[j] = temp;
            }
        }

        Order temp = orders[i + 1];
        orders[i + 1] = orders[high];
        orders[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        Order[] orders = {
                new Order(101, "Alice", 250.0),
                new Order(102, "Bob", 99.99),
                new Order(103, "Charlie", 450.0),
                new Order(104, "David", 150.0)
        };

        System.out.println("Original Orders:");
        for (Order o : orders) {
            o.print();
        }

        bubbleSort(orders);
        System.out.println("\nOrders Sorted by Bubble Sort (Low to High Price):");
        for (Order o : orders) {
            o.print();
        }

        orders = new Order[] {
                new Order(101, "Alice", 250.0),
                new Order(102, "Bob", 99.99),
                new Order(103, "Charlie", 450.0),
                new Order(104, "David", 150.0)
        };

        quickSort(orders, 0, orders.length - 1);
        System.out.println("\nOrders Sorted by Quick Sort (Low to High Price):");
        for (Order o : orders) {
            o.print();
        }
    }
}
