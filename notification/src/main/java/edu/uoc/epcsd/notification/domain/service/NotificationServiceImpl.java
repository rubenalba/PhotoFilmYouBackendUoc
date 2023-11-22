package edu.uoc.epcsd.notification.domain.service;

import edu.uoc.epcsd.notification.domain.repository.NotificationRepository;
import edu.uoc.epcsd.notification.infrastructure.kafka.ProductMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    public void notifyProductAvailable(ProductMessage productMessage) {
        notificationRepository.notifyProductAvailable(productMessage);
    }
}
