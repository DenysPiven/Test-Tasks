package com.unitalk.bets;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bets")
public class BetController {
    private final BetService betService = new BetService();

    @PostMapping
    public String placeBet(@RequestParam String carBrand, @RequestParam double amount) {
        try {
            if (amount <= 0) {
                return "Amount must be a positive number.";
            }

            var brand = CarBrand.valueOf(carBrand.toUpperCase());
            var bet = new Bet(brand, amount);

            betService.placeBet(bet);

            return "Bet placed successfully for " + brand + " with amount $" + amount;
        } catch (IllegalArgumentException e) {
            return "Invalid car brand: " + carBrand;
        } catch (Exception e) {
            return "Error placing bet: " + e.getMessage();
        }
    }

    @GetMapping
    public String getBets(@RequestParam(required = false) String carBrand) {
        try {
            if (carBrand != null && !carBrand.isEmpty()) {
                var brand = CarBrand.valueOf(carBrand.toUpperCase());
                var totalBets = betService.getTotalBets(brand);
                return "Total bets for " + brand + ": $" + totalBets;
            } else {
                return "Total bets for all cars: " + betService.getAllBets().toString();
            }
        } catch (IllegalArgumentException e) {
            return "Invalid car brand: " + carBrand;
        } catch (Exception e) {
            return "Error retrieving bets: " + e.getMessage();
        }
    }
}
