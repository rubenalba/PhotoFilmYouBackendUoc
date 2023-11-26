package edu.uoc.epcsd.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AlertRepositoryIntegrationTest {

	@Autowired
	private AlertRepository alertRepository;

	@Test
	public void testCreateAndFindAlert() {
	    Alert alert = new Alert();
	    alert.setUserId((long) 1);
	    alert.setProductId((long) 1);
	    alert.setFrom(LocalDate.now());
	    alert.setTo(LocalDate.now().plusDays(5));

	    Long alertId = alertRepository.createAlert(alert);

	    Alert retrievedAlert = alertRepository.findAlertById(alertId).orElse(null);

	    assertNotNull(retrievedAlert);
	    assertEquals(alert.getUserId(), retrievedAlert.getUserId());
	    assertEquals(alert.getProductId(), retrievedAlert.getProductId());
	    assertEquals(alert.getFrom(), retrievedAlert.getFrom());
	    assertEquals(alert.getTo(), retrievedAlert.getTo());
	}	    
}
