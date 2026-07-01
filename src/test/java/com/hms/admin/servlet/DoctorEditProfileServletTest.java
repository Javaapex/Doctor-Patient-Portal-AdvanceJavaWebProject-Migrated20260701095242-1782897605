package com.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    private DoctorEditProfileServlet servlet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        servlet = new DoctorEditProfileServlet();
        when(req.getSession()).thenReturn(session);
        when(req.getParameter("fullName")).thenReturn("Dr. John Doe");
        when(req.getParameter("dateOfBirth")).thenReturn("1980-01-01");
        when(req.getParameter("qualification")).thenReturn("MD");
        when(req.getParameter("specialist")).thenReturn("Cardiology");
        when(req.getParameter("email")).thenReturn("john.doe@example.com");
        when(req.getParameter("phone")).thenReturn("1234567890");
        when(req.getParameter("doctorId")).thenReturn("1");
        when(DBConnection.getConn()).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    void doPost_SuccessfulUpdate_RedirectsToEditProfileWithSuccessMessage() throws ServletException, IOException {
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(doctorDAO.getDoctorById(1)).thenReturn(new Doctor(1, "Dr. John Doe", "1980-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", ""));

        servlet.doPost(req, resp);

        verify(session).setAttribute("successMsgForD", "Doctor update Successfully");
        verify(session).setAttribute("doctorObj", any(Doctor.class));
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    void doPost_FailedUpdate_RedirectsToEditProfileWithError() throws ServletException, IOException {
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        servlet.doPost(req, resp);

        verify(session).setAttribute("errorMsgForD", "Something went wrong on server!");
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    void doPost_ExceptionThrown_LogsErrorAndRedirects() throws ServletException, IOException {
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenThrow(new RuntimeException("Database error"));

        servlet.doPost(req, resp);

        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }
}