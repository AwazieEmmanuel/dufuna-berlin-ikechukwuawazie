package com.dufuna.berlin.ikechukwuawazie.lekki;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;
import com.dufuna.berlin.ikechukwuawazie.service.MockLekkiPropertyService;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {

        MockLekkiPropertyService propertyService = new MockLekkiPropertyService();

        // Create multiple properties
        LekkiProperty property1 = new LekkiProperty();
        property1.setPropertyId(1L);
        property1.setAddress("Lekki Phase 1");

        LekkiProperty property2 = new LekkiProperty();
        property2.setPropertyId(2L);
        property2.setAddress("Victoria Island");

        LekkiProperty property3 = new LekkiProperty();
        property3.setPropertyId(3L);
        property3.setAddress("Ikoyi");

        // Save properties using a for loop
        LekkiProperty[] properties = {property1, property2, property3};

        for (LekkiProperty property : properties) {
            propertyService.saveProperty(property);
        }

        // Retrieve a single property
        LekkiProperty retrievedProperty = propertyService.getProperty(2L);
        System.out.println("Retrieved property: " + retrievedProperty);

        // Retrieve all properties
        System.out.println("All saved properties:");

        for (LekkiProperty property : propertyService.getProperties()) {
            System.out.println(property);
        }

        // Update an existing property
        property2.setAddress("Victoria Island - Updated");
        propertyService.updateProperty(property2);

        System.out.println("After updating property:");
        System.out.println(propertyService.getProperty(2L));
    }
}