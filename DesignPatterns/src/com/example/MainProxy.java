package com.example;

public class MainProxy {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("nature_photo.jpg");

        image1.display();

        System.out.println("-----------------------");

        image1.display();

        System.out.println("-----------------------");

        Image image2 = new ProxyImage("city_view.png");
        image2.display();
    }
}
