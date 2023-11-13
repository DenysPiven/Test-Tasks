package com.unitalk.bets;

public class Bet {
    private CarBrand carBrand;
    private double amount;

    public Bet(CarBrand carBrand, double amount) {
        this.carBrand = carBrand;
        this.amount = amount;
    }

    public CarBrand getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(CarBrand carBrand) {
        this.carBrand = carBrand;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
