
package com.dufuna.berlin.ikechukwuawazie.tax.service;

import com.dufuna.berlin.ikechukwuawazie.tax.TaxBracket;
import com.dufuna.berlin.ikechukwuawazie.tax.repository.TaxBracketRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TaxCalculationServiceTest {

    @Test
    void shouldCalculateTaxUsingMultipleBrackets() {

        TaxBracketRepository repository = mock(TaxBracketRepository.class);

        when(repository.findAll()).thenReturn(List.of(
                new TaxBracket(0, 1000, 0.10),
                new TaxBracket(1000, 3000, 0.20)
        ));

        TaxCalculationService service = new TaxCalculationService(repository);

        double tax = service.calculateTax(2000);

        assertEquals(300.0, tax, 0.01);
    }

    @Test
    void shouldReturnZeroTaxForZeroIncome() {

        TaxBracketRepository repository = mock(TaxBracketRepository.class);

        when(repository.findAll()).thenReturn(
                List.of(new TaxBracket(0, 1000, 0.10))
        );

        TaxCalculationService service = new TaxCalculationService(repository);

        double tax = service.calculateTax(0);

        assertEquals(0.0, tax, 0.01);
    }
}
