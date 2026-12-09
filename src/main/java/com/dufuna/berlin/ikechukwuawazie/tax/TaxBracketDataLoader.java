package com.dufuna.berlin.ikechukwuawazie.tax;

import com.dufuna.berlin.ikechukwuawazie.tax.repository.TaxBracketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TaxBracketDataLoader implements CommandLineRunner {

    private final TaxBracketRepository repository;

    public TaxBracketDataLoader(TaxBracketRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (repository.count() == 0) {
            repository.save(new TaxBracket(0, 1000, 0.10));
            repository.save(new TaxBracket(1000, 3000, 0.20));
        }
    }
}