package edu.uoc.epcsd.notification.infrastructure.repository;

import edu.uoc.epcsd.notification.domain.repository.NotificationRepository;
import edu.uoc.epcsd.notification.infrastructure.email.EmailService;
import edu.uoc.epcsd.notification.infrastructure.kafka.ProductMessage;
import edu.uoc.epcsd.notification.infrastructure.rest.dtos.GetProductResponse;
import edu.uoc.epcsd.notification.infrastructure.rest.dtos.GetUserResponse;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

@Repository
@RequiredArgsConstructor
@Slf4j
public class NotificationRepositoryImpl implements NotificationRepository {

  @Value("${userService.getUsersToAlert.url}")
  private String userServiceUrl;

  @Value("${productService.getProductDetails.url}")
  private String productServiceUrl;

  private final EmailService emailService;

  private final RestTemplate restTemplate;


  @Override
  public void notifyProductAvailable(ProductMessage productMessage) {
      GetProductResponse product =
          restTemplate.getForEntity(productServiceUrl, GetProductResponse.class, productMessage.getProductId()).getBody();
      GetUserResponse[] usersToAlert =
          restTemplate.getForEntity(userServiceUrl, GetUserResponse[].class, productMessage.getProductId(), LocalDate.now()).getBody();

      String subject = "Notification Availability of your product";

      for(GetUserResponse user : usersToAlert){
        String body = "Sending an email to user "+user.getFullName()+" at  to notify new units available on product "+product.getName()+" .";
        emailService.send(body,subject, user.getEmail());
        log.info("Email has been sent to user " + user.getEmail());
      }
    }
  }
