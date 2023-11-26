package edu.uoc.epcsd.user.unitTests;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import edu.uoc.epcsd.user.domain.service.AlertService;
import edu.uoc.epcsd.user.domain.service.AlertServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class AlertServiceUnitTest {
	
    @Test
    public void testFindAllAlerts() {
        // Mock AlertRepository
        AlertRepository alertRepository = mock(AlertRepository.class);

        // Setup test data
        List<Alert> mockAlerts = Arrays.asList(new Alert(), new Alert());
        when(alertRepository.findAllAlerts()).thenReturn(mockAlerts);

        // Create AlertService with the mocked repository
        AlertService alertService = new AlertServiceImpl(alertRepository);

        // Call the method to test
        List<Alert> result = alertService.findAllAlerts();

        // Verify the result
        assertEquals(mockAlerts, result);
    }
       
    @Test
    public void testFindAlertsByProductAndDate() {   	
    	AlertRepository alertRepository = mock(AlertRepository.class);
    	
        Long productId = (long) 1;
        LocalDate date = LocalDate.now();
        List<Alert> mockAlerts = new ArrayList<>();
        when(alertRepository.findAlertsByProductAndDate(
                productId, date)).thenReturn(mockAlerts);
        		
        AlertService alertService = new AlertServiceImpl(alertRepository);
        List<Alert> result = alertService.findAlertsByProductAndDate(productId, date);

        assertEquals(mockAlerts, result);
        
    }

    @Test
    public void testFindAlertsByUserAndInterval() {
    	AlertRepository alertRepository = mock(AlertRepository.class);
    	
        Long userId = (long) 1;
        LocalDate fromDate = LocalDate.now();
        LocalDate toDate = LocalDate.now().plusDays(1);
        List<Alert> mockAlerts = new ArrayList<>();
        when(alertRepository.findAlertsByUserAndInterval(
        		userId, fromDate, toDate)).thenReturn(mockAlerts);
        
        AlertService alertService = new AlertServiceImpl(alertRepository);
        List<Alert> result = alertService.findAlertsByUserAndInterval(userId, fromDate, toDate);

        assertEquals(mockAlerts, result);
    }

    @Test
    public void testDeleteAlert() {
    	AlertRepository alertRepository = mock(AlertRepository.class);
    	
        Long alertId = (long) 1;

        AlertService alertService = new AlertServiceImpl(alertRepository);
        alertService.deleteAlert(alertId);

        verify(alertRepository).deleteAlertById(alertId);
    }

    @Test
    public void testFindAlertsByUserId() {
    	AlertRepository alertRepository = mock(AlertRepository.class);
    	
        Long userId = (long) 1;
        List<Alert> mockAlerts = new ArrayList<>();
        when(alertRepository.findAlertsByUserId(userId)).thenReturn(mockAlerts);
        
        AlertService alertService = new AlertServiceImpl(alertRepository);
        List<Alert> result = alertService.findAlertsByUserId(userId);

        assertEquals(mockAlerts, result);
    }
        
}
