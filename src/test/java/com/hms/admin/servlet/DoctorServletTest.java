package com.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DoctorServletTest {

    private DoctorServlet doctorServlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private DoctorDAO doctorDAO;
    private MockedStatic<DBConnection> dbConnectionMockedStatic;

    @BeforeEach
    void setUp() {
        doctorServlet = new DoctorServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        doctorDAO = mock(DoctorDAO.class);

        when(request.getParameter("fullName")).thenReturn("Dr. John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1980-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("password")).thenReturn("securePassword");

        when(request.getSession()).thenReturn(session);

        dbConnectionMockedStatic = mockStatic(DBConnection.class);
        when(DBConnection.getConn()).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    void doPost_SuccessfulRegistration_RedirectsToDoctorPageWithSuccessMessage() throws ServletException, IOException {
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        try (MockedStatic<DoctorDAO> doctorDAOMockedStatic = mockStatic(DoctorDAO.class)) {
            doctorDAOMockedStatic.when(() -> DoctorDAO.class);
            doCallRealMethod().when(doctorDAO).registerDoctor(any(Doctor.class));

            doctorServlet.doPost(request, response);

            verify(session).setAttribute("successMsg", "Doctor added Successfully");
            verify(response).sendRedirect("admin/doctor.jsp");
        }
    }

    @Test
    void doPost_FailedRegistration_RedirectsToDoctorPageWithError() throws ServletException, IOException {
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(false);

        try (MockedStatic<DoctorDAO> doctorDAOMockedStatic = mockStatic(DoctorDAO.class)) {
            doctorDAOMockedStatic.when(() -> DoctorDAO.class);
            doCallRealMethod().when(doctorDAO).registerDoctor(any(Doctor.class));

            doctorServlet.doPost(request, response);

            verify(session).setAttribute("errorMsg", "Something went wrong on server!");
            verify(response).sendRedirect("admin/doctor.jsp");
        }
    }

    @Test
    void doPost_ExceptionThrown_LogsErrorAndRedirects() throws ServletException, IOException {
        doThrow(new RuntimeException("Database error")).when(doctorDAO).registerDoctor(any(Doctor.class));

        try (MockedStatic<DoctorDAO> doctorDAOMockedStatic = mockStatic(DoctorDAO.class)) {
            doctorDAOMockedStatic.when(() -> DoctorDAO.class);
            doCallRealMethod().when(doctorDAO).registerDoctor(any(Doctor.class));

            doctorServlet.doPost(request, response);

            verify(response).sendRedirect("admin/doctor.jsp");
        }
    }
}