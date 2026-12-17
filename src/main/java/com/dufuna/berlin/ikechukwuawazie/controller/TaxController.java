
package com.dufuna.berlin.ikechukwuawazie.controller;

import com.dufuna.berlin.ikechukwuawazie.tax.service.TaxCalculationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaxController {

    private final TaxCalculationService taxCalculationService;

    public TaxController(TaxCalculationService taxCalculationService) {
        this.taxCalculationService = taxCalculationService;
    }

    @GetMapping("/api/tax/calculate")
    public double calculateTax(@RequestParam double income) {
        return taxCalculationService.calculateTax(income);
    }
}
