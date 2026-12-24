package com.onehundreddays.phaseOne;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DayThree {
    //  Demonstrates arithmetic, comparison, and logical operators in a tip calculator.
    public static void main(String[] args) {
        double billAmount = 125.00;
        int tipPercent = 20;
        int partySize = 4;

        // 1. COMPARISON & LOGICAL OPERATORS: Validate inputs
        boolean validBill = billAmount > 0 && Double.isFinite(billAmount);
        boolean validTip = tipPercent >= 0 && tipPercent <= 100;
        boolean validParty = partySize >= 1;

        if (!(validBill && validTip && validParty)) {
            System.out.println("Invalid inputs. Please try again.");
            return;
        }

        // 2. ARITHMETIC OPERATORS: Calculate tip and totals
        double tipRate = tipPercent / 100.0; // 100.0 avoids integer division
        double tipAmount = billAmount * tipRate;
        double totalBill = billAmount + tipAmount;

        // Assignment & modulo example (splitting / remainder)
        double perPersonExact = totalBill / partySize;
        int centsTotal = (int) Math.round(totalBill * 100);
        int remainderCents = centsTotal % partySize;

        // 3. COMPARISON & LOGICAL OPERATORS: Business rules / tiers
        boolean isLargeParty = partySize >= 6;
        String serviceTier = (tipPercent >= 20) ? "Generous" : (tipPercent >= 15) ? "Standard" : "Low";

        // Format currency cleanly (BigDecimal for display rounding)
        BigDecimal tipRounded = BigDecimal.valueOf(tipAmount).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalRounded = BigDecimal.valueOf(totalBill).setScale(2, RoundingMode.HALF_UP);
        BigDecimal perPersonRounded = BigDecimal.valueOf(perPersonExact).setScale(2, RoundingMode.HALF_UP);

        System.out.printf("Tip (%d%%): $%s%n", tipPercent, tipRounded);
        System.out.printf("Total: $%s (%s)%n", totalRounded, serviceTier);
        System.out.printf("Per person: $%s (remainder: %d¢)%n", perPersonRounded, remainderCents);
    }
}
