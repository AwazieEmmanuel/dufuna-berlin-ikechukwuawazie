package com.dufuna.berlin.ikechukwuawazie.service;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;

import java.util.List;

public interface LekkiPropertyService {

    LekkiProperty saveProperty(LekkiProperty property);

    LekkiProperty getProperty(Long propertyId);

    List<LekkiProperty> getProperties();

    LekkiProperty updateProperty(LekkiProperty property);
}