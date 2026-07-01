package com.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SpecialistDAOTest {

    @Mock
    private Connection mockConn;

    @Mock
    private PreparedStatement mockPstmt;

    @Mock
    private ResultSet mockRs;

    private SpecialistDAO specialistDAO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        specialistDAO = new SpecialistDAO(mockConn);
    }

    @Test
    void testAddSpecialist_Success() throws SQLException {
        when(mockConn.prepareStatement(anyString())).thenReturn(mockPstmt);
        doNothing().when(mockPstmt).executeUpdate();

        boolean result = specialistDAO.addSpecialist("Cardiology");

        assertTrue(result);
        verify(mockPstmt).setString(1, "Cardiology");
        verify(mockPstmt).executeUpdate();
    }

    @Test
    void testAddSpecialist_ExceptionThrown_ReturnsFalse() throws SQLException {
        when(mockConn.prepareStatement(anyString())).thenThrow(new SQLException("Database error"));

        boolean result = specialistDAO.addSpecialist("Neurology");

        assertFalse(result);
    }

    @Test
    void testGetAllSpecialist_EmptyResultSet_ReturnsEmptyList() throws SQLException {
        when(mockConn.prepareStatement(anyString())).thenReturn(mockPstmt);
        when(mockPstmt.executeQuery()).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(false);

        List<Specialist> result = specialistDAO.getAllSpecialist();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(mockRs).next();
    }

    @Test
    void testGetAllSpecialist_WithResults_ReturnsPopulatedList() throws SQLException {
        when(mockConn.prepareStatement(anyString())).thenReturn(mockPstmt);
        when(mockPstmt.executeQuery()).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(true, false);
        when(mockRs.getInt(1)).thenReturn(1);
        when(mockRs.getString(2)).thenReturn("Orthopedics");

        List<Specialist> result = specialistDAO.getAllSpecialist();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getId());
        assertEquals("Orthopedics", result.get(0).getSpecialistName());
    }

    @Test
    void testGetAllSpecialist_ExceptionThrown_ReturnsEmptyList() throws SQLException {
        when(mockConn.prepareStatement(anyString())).thenThrow(new SQLException("DB Error"));

        List<Specialist> result = specialistDAO.getAllSpecialist();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}