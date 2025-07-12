package com.example;

public class MainObserver {
    public static void main(String[] args) {
        StockMarket appleStock = new StockMarket("AAPL", 150.00);

        Observer mobileApp = new MobileApp("StockTracker");
        Observer webApp = new WebApp("StockWeb");

        appleStock.registerObserver(mobileApp);
        appleStock.registerObserver(webApp);

        appleStock.setStockPrice(155.00);
        System.out.println("-----");

        appleStock.removeObserver(webApp);
        appleStock.setStockPrice(160.50);
    }
}
