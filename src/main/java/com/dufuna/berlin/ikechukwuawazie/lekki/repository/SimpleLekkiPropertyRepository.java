package com.dufuna.berlin.ikechukwuawazie.lekki.repository;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;

import java.util.List;

public interface SimpleLekkiPropertyRepository {

    LekkiProperty save(LekkiProperty property);

    LekkiProperty findById(Long propertyId);

    List<LekkiProperty> findAll();

    LekkiProperty update(LekkiProperty property);
}