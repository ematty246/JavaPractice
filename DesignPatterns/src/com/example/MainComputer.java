package com.example;

public class MainComputer {
    public static void main(String[] args) {
        Computer basicComputer = new Computer.Builder("Intel i3", "8GB")
                .build();
        Computer gamingComputer = new Computer.Builder("Intel i9", "32GB")
                .setStorage("1TB SSD")
                .setGraphicsCard("NVIDIA RTX 4080")
                .build();
        Computer midRangeComputer = new Computer.Builder("AMD Ryzen 5", "16GB")
                .setStorage("512GB SSD")
                .build();
        basicComputer.showConfiguration();
        gamingComputer.showConfiguration();
        midRangeComputer.showConfiguration();
    }
}
