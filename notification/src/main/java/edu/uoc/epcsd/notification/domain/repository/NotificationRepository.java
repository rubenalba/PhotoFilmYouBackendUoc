package edu.uoc.epcsd.notification.domain.repository;

import edu.uoc.epcsd.notification.infrastructure.kafka.ProductMessage;

public interface NotificationRepository {

  void notifyProductAvailable(ProductMessage productMessage);

}
