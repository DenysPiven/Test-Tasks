package com.unitalk.bets;

import java.util.concurrent.ConcurrentHashMap;

public class BetService {
    private final ConcurrentHashMap<CarBrand, Double> bets = new ConcurrentHashMap<>();

    public void placeBet(Bet bet) {
        bets.merge(bet.getCarBrand(), bet.getAmount(), Double::sum);
    }

    public double getTotalBets(CarBrand carBrand) {
        return bets.getOrDefault(carBrand, 0.0);
    }

    public ConcurrentHashMap<CarBrand, Double> getAllBets() {
        return new ConcurrentHashMap<>(bets);
    }
}
