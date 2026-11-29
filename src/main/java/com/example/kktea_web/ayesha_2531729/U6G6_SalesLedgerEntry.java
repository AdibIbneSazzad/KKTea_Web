package com.example.kktea_web.ayesha_2531729;

public class U6G6_SalesLedgerEntry {
    private int boxesSold;
    private double weight;
    private double revenue;

    public U6G6_SalesLedgerEntry(int boxesSold, double weight, double revenue) {
        this.boxesSold = boxesSold;
        this.weight = weight;
        this.revenue = revenue;
    }

    public int getBoxesSold() {
        return boxesSold;
    }

    public void setBoxesSold(int boxesSold) {
        this.boxesSold = boxesSold;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
}