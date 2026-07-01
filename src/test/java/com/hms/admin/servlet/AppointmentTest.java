package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    private Appointment appointment;

    @BeforeEach
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void testDefaultConstructor() {
        assertNotNull(appointment);
        assertEquals(0, appointment.getId());
        assertEquals(0, appointment.getUserId());
        assertNull(appointment.getFullName());
        assertNull(appointment.getGender());
        assertNull(appointment.getAge());
        assertNull(appointment.getAppointmentDate());
        assertNull(appointment.getEmail());
        assertNull(appointment.getPhone());
        assertNull(appointment.getDiseases());
        assertEquals(0, appointment.getDoctorId());
        assertNull(appointment.getAddress());
        assertNull(appointment.getStatus());
    }

    @Test
    public void testFullConstructor() {
        Appointment fullAppointment = new Appointment(
            1, 2, "John Doe", "Male", "30", "2023-10-10",
            "john@example.com", "1234567890", "Headache", 5,
            "123 Main St", "Pending"
        );

        assertEquals(1, fullAppointment.getId());
        assertEquals(2, fullAppointment.getUserId());
        assertEquals("John Doe", fullAppointment.getFullName());
        assertEquals("Male", fullAppointment.getGender());
        assertEquals("30", fullAppointment.getAge());
        assertEquals("2023-10-10", fullAppointment.getAppointmentDate());
        assertEquals("john@example.com", fullAppointment.getEmail());
        assertEquals("1234567890", fullAppointment.getPhone());
        assertEquals("Headache", fullAppointment.getDiseases());
        assertEquals(5, fullAppointment.getDoctorId());
        assertEquals("123 Main St", fullAppointment.getAddress());
        assertEquals("Pending", fullAppointment.getStatus());
    }

    @Test
    public void testPartialConstructor() {
        Appointment partialAppointment = new Appointment(
            2, "Jane Smith", "Female", "25", "2023-11-15",
            "jane@example.com", "0987654321", "Fever", 3,
            "456 Oak Ave", "Confirmed"
        );

        assertEquals(0, partialAppointment.getId());
        assertEquals(2, partialAppointment.getUserId());
        assertEquals("Jane Smith", partialAppointment.getFullName());
        assertEquals("Female", partialAppointment.getGender());
        assertEquals("25", partialAppointment.getAge());
        assertEquals("2023-11-15", partialAppointment.getAppointmentDate());
        assertEquals("jane@example.com", partialAppointment.getEmail());
        assertEquals("0987654321", partialAppointment.getPhone());
        assertEquals("Fever", partialAppointment.getDiseases());
        assertEquals(3, partialAppointment.getDoctorId());
        assertEquals("456 Oak Ave", partialAppointment.getAddress());
        assertEquals("Confirmed", partialAppointment.getStatus());
    }

    @Test
    public void testSettersAndGetters() {
        appointment.setId(10);
        appointment.setUserId(20);
        appointment.setFullName("Alice Johnson");
        appointment.setGender("Female");
        appointment.setAge("28");
        appointment.setAppointmentDate("2023-12-01");
        appointment.setEmail("alice@example.com");
        appointment.setPhone("5551234567");
        appointment.setDiseases("Back Pain");
        appointment.setDoctorId(7);
        appointment.setAddress("789 Pine Rd");
        appointment.setStatus("Cancelled");

        assertEquals(10, appointment.getId());
        assertEquals(20, appointment.getUserId());
        assertEquals("Alice Johnson", appointment.getFullName());
        assertEquals("Female", appointment.getGender());
        assertEquals("28", appointment.getAge());
        assertEquals("2023-12-01", appointment.getAppointmentDate());
        assertEquals("alice@example.com", appointment.getEmail());
        assertEquals("5551234567", appointment.getPhone());
        assertEquals("Back Pain", appointment.getDiseases());
        assertEquals(7, appointment.getDoctorId());
        assertEquals("789 Pine Rd", appointment.getAddress());
        assertEquals("Cancelled", appointment.getStatus());
    }

    @Test
    public void testNullValuesInSetters() {
        appointment.setFullName(null);
        appointment.setGender(null);
        appointment.setAge(null);
        appointment.setAppointmentDate(null);
        appointment.setEmail(null);
        appointment.setPhone(null);
        appointment.setDiseases(null);
        appointment.setAddress(null);
        appointment.setStatus(null);

        assertNull(appointment.getFullName());
        assertNull(appointment.getGender());
        assertNull(appointment.getAge());
        assertNull(appointment.getAppointmentDate());
        assertNull(appointment.getEmail());
        assertNull(appointment.getPhone());
        assertNull(appointment.getDiseases());
        assertNull(appointment.getAddress());
        assertNull(appointment.getStatus());
    }

    @Test
    public void testEdgeCaseEmptyStrings() {
        appointment.setFullName("");
        appointment.setGender("");
        appointment.setAge("");
        appointment.setAppointmentDate("");
        appointment.setEmail("");
        appointment.setPhone("");
        appointment.setDiseases("");
        appointment.setAddress("");
        appointment.setStatus("");

        assertEquals("", appointment.getFullName());
        assertEquals("", appointment.getGender());
        assertEquals("", appointment.getAge());
        assertEquals("", appointment.getAppointmentDate());
        assertEquals("", appointment.getEmail());
        assertEquals("", appointment.getPhone());
        assertEquals("", appointment.getDiseases());
        assertEquals("", appointment.getAddress());
        assertEquals("", appointment.getStatus());
    }
}