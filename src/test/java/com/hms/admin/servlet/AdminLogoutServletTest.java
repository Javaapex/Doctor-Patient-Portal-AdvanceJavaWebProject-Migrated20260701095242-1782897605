package com.hms.admin.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import static org.mockito.Mockito.*;

class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    private AdminLogoutServlet servlet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        servlet = new AdminLogoutServlet();
        when(req.getSession()).thenReturn(session);
    }

    @Test
    void doGet_shouldRemoveAdminObjFromSession() throws ServletException, IOException {
        servlet.doGet(req, resp);

        verify(session).removeAttribute("adminObj");
    }

    @Test
    void doGet_shouldSetSuccessMessageInSession() throws ServletException, IOException {
        servlet.doGet(req, resp);

        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
    }

    @Test
    void doGet_shouldRedirectToAdminLoginJsp() throws ServletException, IOException {
        servlet.doGet(req, resp);

        verify(resp).sendRedirect("admin_login.jsp");
    }
}