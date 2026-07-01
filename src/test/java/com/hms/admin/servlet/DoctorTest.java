package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class DoctorTest {

    private Doctor doctor;

    @BeforeEach
    public void setUp() {
        doctor = new Doctor();
    }

    @Test
    public void testDefaultConstructor() {
        assertNotNull(doctor);
        assertEquals(0, doctor.getId());
        assertNull(doctor.getFullName());
        assertNull(doctor.getDateOfBirth());
        assertNull(doctor.getQualification());
        assertNull(doctor.getSpecialist());
        assertNull(doctor.getEmail());
        assertNull(doctor.getPhone());
        assertNull(doctor.getPassword());
    }

    @Test
    public void testParameterizedConstructorWithoutId() {
        Doctor doc = new Doctor("John Doe", "1980-01-01", "MD", "Cardiology", "john@example.com", "1234567890", "pass123");
        assertEquals("John Doe", doc.getFullName());
        assertEquals("1980-01-01", doc.getDateOfBirth());
        assertEquals("MD", doc.getQualification());
        assertEquals("Cardiology", doc.getSpecialist());
        assertEquals("john@example.com", doc.getEmail());
        assertEquals("1234567890", doc.getPhone());
        assertEquals("pass123", doc.getPassword());
        assertEquals(0, doc.getId());
    }

    @Test
    public void testParameterizedConstructorWithId() {
        Doctor doc = new Doctor(1, "Jane Smith", "1975-05-15", "PhD", "Neurology", "jane@example.com", "0987654321", "securePass");
        assertEquals(1, doc.getId());
        assertEquals("Jane Smith", doc.getFullName());
        assertEquals("1975-05-15", doc.getDateOfBirth());
        assertEquals("PhD", doc.getQualification());
        assertEquals("Neurology", doc.getSpecialist());
        assertEquals("jane@example.com", doc.getEmail());
        assertEquals("0987654321", doc.getPhone());
        assertEquals("securePass", doc.getPassword());
    }

    @Test
    public void testSettersAndGetters() {
        doctor.setId(10);
        doctor.setFullName("Dr. Alex Johnson");
        doctor.setDateOfBirth("1985-03-22");
        doctor.setQualification("MBBS");
        doctor.setSpecialist("Pediatrics");
        doctor.setEmail("alex.johnson@example.com");
        doctor.setPhone("555-0123");
        doctor.setPassword("mypassword");

        assertEquals(10, doctor.getId());
        assertEquals("Dr. Alex Johnson", doctor.getFullName());
        assertEquals("1985-03-22", doctor.getDateOfBirth());
        assertEquals("MBBS", doctor.getQualification());
        assertEquals("Pediatrics", doctor.getSpecialist());
        assertEquals("alex.johnson@example.com", doctor.getEmail());
        assertEquals("555-0123", doctor.getPhone());
        assertEquals("mypassword", doctor.getPassword());
    }

    @Test
    public void testNullValuesInSetters() {
        doctor.setId(0);
        doctor.setFullName(null);
        doctor.setDateOfBirth(null);
        doctor.setQualification(null);
        doctor.setSpecialist(null);
        doctor.setEmail(null);
        doctor.setPhone(null);
        doctor.setPassword(null);

        assertEquals(0, doctor.getId());
        assertNull(doctor.getFullName());
        assertNull(doctor.getDateOfBirth());
        assertNull(doctor.getQualification());
        assertNull(doctor.getSpecialist());
        assertNull(doctor.getEmail());
        assertNull(doctor.getPhone());
        assertNull(doctor.getPassword());
    }

    @Test
    public void testEdgeCaseEmptyStrings() {
        doctor.setFullName("");
        doctor.setEmail("");
        doctor.setPhone("");

        assertEquals("", doctor.getFullName());
        assertEquals("", doctor.getEmail());
        assertEquals("", doctor.getPhone());
    }
}