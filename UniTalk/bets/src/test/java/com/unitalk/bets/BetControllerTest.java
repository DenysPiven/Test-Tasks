package com.unitalk.bets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BetControllerTest {
    private BetController betController;

    @BeforeEach
    public void setUp() {
        betController = new BetController();
    }

    @Test
    public void testPlaceBetSuccess() {
        var response = betController.placeBet("FERRARI", 100.0);

        assertEquals("Bet placed successfully for FERRARI with amount $100.0", response);
    }

    @Test
    public void testPlaceBetInvalidCarBrand() {
        var response = betController.placeBet("TOYOTA123", 100.0);

        assertEquals("Invalid car brand: TOYOTA123", response);
    }

    @Test
    public void testPlaceBetNegativeAmount() {
        var response = betController.placeBet("FERRARI", -50.0);

        assertEquals("Amount must be a positive number.", response);
    }

    @Test
    public void testGetBetsForSpecificCarBrand() {
        betController.placeBet("FERRARI", 100.0);
        betController.placeBet("FERRARI", 200.0);

        var response = betController.getBets("FERRARI");

        assertEquals("Total bets for FERRARI: $300.0", response);
    }

    @Test
    public void testGetBetsForAllCarBrands() {
        betController.placeBet("FERRARI", 100.0);
        betController.placeBet("BMW", 200.0);

        var response = betController.getBets(null);

        assertEquals("Total bets for all cars: {FERRARI=100.0, BMW=200.0}", response);
    }

    @Test
    public void testGetBetsInvalidCarBrand() {
        var response = betController.getBets("TOYOTA123");

        assertEquals("Invalid car brand: TOYOTA123", response);
    }
}
