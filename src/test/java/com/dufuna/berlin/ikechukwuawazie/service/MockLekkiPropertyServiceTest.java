
package com.dufuna.berlin.ikechukwuawazie.service;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MockLekkiPropertyServiceTest {

    private MockLekkiPropertyService service;

    @BeforeEach
    void setUp() {
        service = new MockLekkiPropertyService();
    }

    @Test
    void shouldSaveProperty() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(1L);

        LekkiProperty savedProperty = service.saveProperty(property);

        assertNotNull(savedProperty);
        assertEquals(1L, savedProperty.getPropertyId());
    }

    @Test
    void shouldRetrievePropertyById() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(2L);

        service.saveProperty(property);

        LekkiProperty foundProperty = service.getProperty(2L);

        assertNotNull(foundProperty);
        assertEquals(2L, foundProperty.getPropertyId());
    }

    @Test
    void shouldRetrieveAllProperties() {
        LekkiProperty firstProperty = new LekkiProperty();
        firstProperty.setPropertyId(3L);

        LekkiProperty secondProperty = new LekkiProperty();
        secondProperty.setPropertyId(4L);

        service.saveProperty(firstProperty);
        service.saveProperty(secondProperty);

        List<LekkiProperty> properties = service.getProperties();

        assertEquals(2, properties.size());
    }

    @Test
    void shouldUpdateProperty() {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(5L);
        property.setAddress("Lekki Phase 1");

        service.saveProperty(property);

        property.setAddress("Lekki Phase 2");

        LekkiProperty updatedProperty = service.updateProperty(property);

        assertNotNull(updatedProperty);
        assertEquals("Lekki Phase 2", updatedProperty.getAddress());
    }
}
