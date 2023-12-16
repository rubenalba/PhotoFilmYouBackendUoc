package edu.uoc.epcsd.user.unitTests;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.AlertEntity;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.AlertRepositoryImpl;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.SpringDataAlertRepository;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.SpringDataUserRepository;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.UserEntity;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

public class AlertRepositoryUnitTest {

    private SpringDataAlertRepository jpaRepository = mock(SpringDataAlertRepository.class);

    private SpringDataUserRepository jpaUserRepository = mock(SpringDataUserRepository.class);

    private AlertRepositoryImpl alertRepository = new AlertRepositoryImpl(jpaRepository,jpaUserRepository);

    UserEntity userEntity = UserEntity.builder()
        .id(1L)
        .fullName("Test")
        .role("user")
        .phoneNumber("66666")
        .email("test@test.com")
        .password("1234")
        .build();

    AlertEntity alertEntity = AlertEntity.builder()
        .id(1L)
        .from(LocalDate.now().minusMonths(6))
        .to(LocalDate.now().plusMonths(6))
        .productId(1L)
        .user(userEntity)
        .build();

    @Test
    public void testFindAllAlerts() {

        when(jpaRepository.findAll()).thenReturn(List.of(alertEntity));

        List<Alert> alerts = alertRepository.findAllAlerts();

        verify(jpaRepository, times(1)).findAll();
        assertTrue(alerts.size() == 1);
    }

    @Test
    public void testFindAlertById() {
        Long alertId = 1L;
        when(jpaRepository.findById(alertId)).thenReturn(Optional.of(alertEntity));

        Optional<Alert> alertOptional = alertRepository.findAlertById(alertId);

        verify(jpaRepository, times(1)).findById(alertId);
        assertTrue(alertOptional.isPresent());
    }

    @Test
    public void testFindAlertsByProductAndDate() {
        Long productId = 1L;
        LocalDate availableOnDate = LocalDate.now();
        when(jpaRepository.findAllByProductIdAndFromLessThanEqualAndToGreaterThanEqual(productId, availableOnDate, availableOnDate))
            .thenReturn(List.of(alertEntity));

        List<Alert> alerts = alertRepository.findAlertsByProductAndDate(productId, availableOnDate);

        verify(jpaRepository, times(1)).findAllByProductIdAndFromLessThanEqualAndToGreaterThanEqual(productId, availableOnDate, availableOnDate);
        assertTrue(alerts.size() == 1);
    }

    @Test
    public void testFindAlertsByUserAndInterval() {
        Long userId = 1L;
        LocalDate fromDate = LocalDate.now();
        LocalDate toDate = LocalDate.now().plusDays(7);
        when(jpaRepository.findAlertsByUserAndInterval(userId, fromDate, toDate))
            .thenReturn(List.of(alertEntity));

        List<Alert> alerts = alertRepository.findAlertsByUserAndInterval(userId, fromDate, toDate);

        verify(jpaRepository, times(1)).findAlertsByUserAndInterval(userId, fromDate, toDate);
        assertTrue(alerts.size() == 1);
    }

    @Test
    public void testFindAlertsByUserId() {
        Long userId = 1L;
        when(jpaRepository.findAlertsByUserId(userId)).thenReturn(List.of(alertEntity));

        List<Alert> alerts = alertRepository.findAlertsByUserId(userId);

        verify(jpaRepository, times(1)).findAlertsByUserId(userId);
        assertTrue(alerts.size() == 1);
    }

    @Test
    public void testCreateAlert() {
        Alert alert = alertEntity.toDomain();
        when(jpaUserRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(jpaRepository.save(alertEntity)).thenReturn(alertEntity);

        Long alertId = alertRepository.createAlert(alert);

        verify(jpaUserRepository, times(1)).findById(alert.getUserId());
        verify(jpaRepository, times(1)).save(alertEntity);
        assertTrue(alertId != null);
    }

    @Test
    public void testDeleteAlertById() {
        Long alertId = 1L;
        alertRepository.deleteAlertById(alertId);

        verify(jpaRepository, times(1)).deleteById(alertId);
    }
}
