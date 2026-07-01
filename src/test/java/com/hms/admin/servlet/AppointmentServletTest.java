package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AppointmentServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private AppointmentServlet appointmentServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2022-01-01");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Disease1,Disease2");
        when(request.getParameter("doctorNameSelect")).thenReturn("1");
        when(request.getParameter("address")).thenReturn("Address1");
    }

    @Test
    public void testDoPost_ValidInput_ReturnsSuccessMessage() throws ServletException, IOException {
        // Arrange
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);

        // Act
        appointmentServlet.doPost(request, response);

        // Assert
        assertEquals("Appointment is recorded Successfully.", response.getAttribute("successMsg"));
    }

    @Test
    public void testDoPost_InvalidInput_ReturnsErrorMessage() throws ServletException, IOException {
        // Arrange
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);

        // Act
        appointmentServlet.doPost(request, response);

        // Assert
        assertEquals("Something went wrong on server!", response.getAttribute("errorMsg"));
    }

    @Test
    public void testDoPost_NullUserId_ThrowsNumberFormatException() {
        // Arrange
        when(request.getParameter("userId")).thenReturn(null);

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyDiseases_ThrowsNullPointerException() {
        // Arrange
        when(request.getParameter("diseases")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> appointmentServlet.doPost(request, response));
    }
}