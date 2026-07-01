package com.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

class DeleteDoctorServletTest {

    private DeleteDoctorServlet deleteDoctorServlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private DoctorDAO doctorDAO;
    private MockedStatic<DBConnection> dbConnectionMockedStatic;

    @BeforeEach
    void setUp() {
        deleteDoctorServlet = new DeleteDoctorServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        doctorDAO = mock(DoctorDAO.class);

        when(request.getSession()).thenReturn(session);
        when(request.getParameter("id")).thenReturn("123");

        dbConnectionMockedStatic = mockStatic(DBConnection.class);
        dbConnectionMockedStatic.when(DBConnection::getConn).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    void doGet_SuccessfulDeletion_RedirectsToViewDoctorWithSuccessMessage() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);

        try (MockedStatic<DoctorDAO> daoMockedStatic = mockStatic(DoctorDAO.class)) {
            daoMockedStatic.when(() -> new DoctorDAO(any())).thenReturn(doctorDAO);

            deleteDoctorServlet.doGet(request, response);

            verify(session).setAttribute("successMsg", "Doctor Deleted Successfully.");
            verify(response).sendRedirect("admin/view_doctor.jsp");
        }
    }

    @Test
    void doGet_FailedDeletion_RedirectsToViewDoctorWithErrorMessag() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(false);

        try (MockedStatic<DoctorDAO> daoMockedStatic = mockStatic(DoctorDAO.class)) {
            daoMockedStatic.when(() -> new DoctorDAO(any())).thenReturn(doctorDAO);

            deleteDoctorServlet.doGet(request, response);

            verify(session).setAttribute("errorMsg", "Something went wrong on server!");
            verify(response).sendRedirect("admin/view_doctor.jsp");
        }
    }

    @Test
    void doGet_InvalidIdParameter_ThrowsNumberFormatException() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn("invalid");

        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    void doGet_NullIdParameter_ThrowsNumberFormatException() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn(null);

        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }
}