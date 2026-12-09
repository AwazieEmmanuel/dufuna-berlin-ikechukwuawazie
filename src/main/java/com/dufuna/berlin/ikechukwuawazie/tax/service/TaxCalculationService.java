
package com.dufuna.berlin.ikechukwuawazie.tax.service;

import com.dufuna.berlin.ikechukwuawazie.tax.TaxBracket;
import com.dufuna.berlin.ikechukwuawazie.tax.repository.TaxBracketRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
public class TaxCalculationService {

    private final TaxBracketRepository repository;

    public TaxCalculationService(TaxBracketRepository repository) {
        this.repository = repository;
    }

    public double calculateTax(double income) {

        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative");
        }

        double totalTax = 0;

        for (TaxBracket bracket : repository.findAll()
                .stream()
                .sorted(Comparator.comparingDouble(TaxBracket::getLowerLimit))
                .toList()) {

            double taxableIncome = Math.min(
                    income, bracket.getUpperLimit()
            ) - bracket.getLowerLimit();

            if (taxableIncome > 0) {
                totalTax += taxableIncome * bracket.getTaxRate();
            }
        }

        return totalTax;
    }
}
