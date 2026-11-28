package com.dufuna.berlin.ikechukwuawazie.service;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;
import com.dufuna.berlin.ikechukwuawazie.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.ikechukwuawazie.lekki.repository.SimpleLekkiPropertyRepositoryImpl;

import java.util.List;

public class MockLekkiPropertyService implements LekkiPropertyService {

    private final SimpleLekkiPropertyRepository repository;

    public MockLekkiPropertyService() {
        this.repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        return repository.save(property);
    }

    @Override
    public LekkiProperty getProperty(Long propertyId) {
        return repository.findById(propertyId);
    }

    @Override
    public List<LekkiProperty> getProperties() {
        return repository.findAll();
    }

    @Override
    public LekkiProperty updateProperty(LekkiProperty property) {
        return repository.update(property);
    }
}