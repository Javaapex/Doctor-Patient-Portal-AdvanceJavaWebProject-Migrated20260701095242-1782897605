package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    void testDefaultConstructor() {
        Specialist defaultSpecialist = new Specialist();
        assertEquals(0, defaultSpecialist.getId());
        assertEquals(null, defaultSpecialist.getSpecialistName());
    }

    @Test
    void testParameterizedConstructor() {
        Specialist parameterizedSpecialist = new Specialist(1, "Specialist1");
        assertEquals(1, parameterizedSpecialist.getId());
        assertEquals("Specialist1", parameterizedSpecialist.getSpecialistName());
    }

    @Test
    void testGetId() {
        Specialist specialist = new Specialist(1, "Specialist1");
        assertEquals(1, specialist.getId());
    }

    @Test
    void testSetId() {
        Specialist specialist = new Specialist(1, "Specialist1");
        specialist.setId(2);
        assertEquals(2, specialist.getId());
    }

    @Test
    void testGetSpecialistName() {
        Specialist specialist = new Specialist(1, "Specialist1");
        assertEquals("Specialist1", specialist.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        Specialist specialist = new Specialist(1, "Specialist1");
        specialist.setSpecialistName("Specialist2");
        assertEquals("Specialist2", specialist.getSpecialistName());
    }

    @Test
    void testNullId() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setId(null));
    }

    @Test
    void testNullSpecialistName() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setSpecialistName(null));
    }
}