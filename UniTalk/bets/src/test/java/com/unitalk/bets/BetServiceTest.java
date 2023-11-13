package com.unitalk.bets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BetServiceTest {
    private BetService betService;

    @BeforeEach
    public void setUp() {
        betService = new BetService();
    }

    @Test
    public void testPlaceBet() {
        var bet = new Bet(CarBrand.FERRARI, 100.0);
        betService.placeBet(bet);

        assertEquals(100.0, betService.getTotalBets(CarBrand.FERRARI));
    }

    @Test
    public void testPlaceMultipleBets() {
        var bet1 = new Bet(CarBrand.FERRARI, 100.0);
        var bet2 = new Bet(CarBrand.BMW, 200.0);

        betService.placeBet(bet1);
        betService.placeBet(bet2);

        var totalBetFerrari = betService.getTotalBets(CarBrand.FERRARI);
        var totalBetBMW = betService.getTotalBets(CarBrand.BMW);

        assertEquals(100.0, totalBetFerrari);
        assertEquals(200.0, totalBetBMW);
    }

    @Test
    public void testGetAllBets() {
        var bet1 = new Bet(CarBrand.FERRARI, 100.0);
        var bet2 = new Bet(CarBrand.BMW, 200.0);

        betService.placeBet(bet1);
        betService.placeBet(bet2);

        Map<CarBrand, Double> allBets = betService.getAllBets();

        assertEquals(2, allBets.size());
        assertEquals(100.0, allBets.get(CarBrand.FERRARI));
        assertEquals(200.0, allBets.get(CarBrand.BMW));
    }
}
