package edu.uoc.epcsd.notification.unitTests;


import edu.uoc.epcsd.notification.domain.service.NotificationServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;


public class NotificationServiceUnitTest {


    @InjectMocks
    private NotificationServiceImpl notificationService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
}
