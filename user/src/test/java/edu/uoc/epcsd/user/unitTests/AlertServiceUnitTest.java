package edu.uoc.epcsd.user.unitTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.uoc.epcsd.user.domain.service.AlertService;
import edu.uoc.epcsd.user.domain.service.AlertServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import java.time.LocalDate;


public class AlertServiceUnitTest {

    @Mock
    private AlertRepository alertRepository;

    @InjectMocks
    private AlertServiceImpl alertService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void testFindAllalerts() {
        // Simulte new alerts
        List<Alert> alertList = new ArrayList<>();
        Alert alert1 = Alert.builder()
                .id(1L)
                .from(LocalDate.of(2022, 10, 10))
                .to(LocalDate.of(2023, 10, 10))
                .productId(1L)
                .userId(1L)
                .build();
        alertList.add(alert1);

        Alert alert2 = Alert.builder()
                .id(2L)
                .from(LocalDate.of(2022, 11, 10))
                .to(LocalDate.of(2023, 12, 20))
                .productId(1L)
                .userId(2L)
                .build();
        alertList.add(alert2);

        // Simulate repository to return created 2 alerts
        when(alertRepository.findAllAlerts()).thenReturn(alertList);

        // Call service method
        List<Alert> result = alertService.findAllAlerts();

        // Verify result of service with simulated repository
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getUserId());
        assertEquals(2L, result.get(1).getUserId());
    }

    @Test
    public void testFindAlertById() {
        // Simulate id of alert to find
        long alertId = 1L;

        // Simulate alert to find
        Alert alert1 = Alert.builder()
                .id(1L)
                .from(LocalDate.of(2022, 10, 10))
                .to(LocalDate.of(2023, 10, 10))
                .productId(1L)
                .userId(1L)
                .build();

        // Simulate repository function to return created alert1
        when(alertRepository.findAlertById(alertId)).thenReturn(Optional.of(alert1));

        // Call method of service
        Optional<Alert> result = alertService.findAlertById(alertId);

        // Verify result of service with simulated repository
        assertEquals(1L, result.get().getProductId());
        assertEquals(LocalDate.of(2022, 10, 10).toString(), result.get().getFrom().toString());
    }


}
