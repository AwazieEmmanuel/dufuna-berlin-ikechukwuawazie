
package com.dufuna.berlin.ikechukwuawazie.lekki.repository;

import com.dufuna.berlin.ikechukwuawazie.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimpleLekkiPropertyRepositoryImplTest {

    private SimpleLekkiPropertyRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    private LekkiProperty createProperty(Long id, String address) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setAddress(address);
        property.setType("Duplex");
        return property;
    }

    @Test
    void shouldSaveProperty() {
        LekkiProperty property = createProperty(1L, "Lekki Phase 1");

        LekkiProperty savedProperty = repository.save(property);

        assertEquals(property, savedProperty);
    }

    @Test
    void shouldFindPropertyById() {
        LekkiProperty property = createProperty(1L, "Lekki Phase 1");
        repository.save(property);

        LekkiProperty foundProperty = repository.findById(1L);

        assertEquals(property, foundProperty);
    }

    @Test
    void shouldReturnAllProperties() {
        repository.save(createProperty(1L, "Lekki Phase 1"));
        repository.save(createProperty(2L, "Victoria Island"));

        List<LekkiProperty> properties = repository.findAll();

        assertEquals(2, properties.size());
    }

    @Test
    void shouldUpdateExistingProperty() {
        repository.save(createProperty(1L, "Lekki Phase 1"));

        LekkiProperty updatedProperty =
                createProperty(1L, "Ikoyi");

        LekkiProperty result = repository.update(updatedProperty);

        assertEquals("Ikoyi", result.getAddress());
        assertEquals("Ikoyi", repository.findById(1L).getAddress());
    }

    @Test
    void shouldReturnNullWhenUpdatingNonExistingProperty() {
        LekkiProperty property = createProperty(5L, "Ikoyi");

        LekkiProperty result = repository.update(property);

        assertNull(result);
    }
}
