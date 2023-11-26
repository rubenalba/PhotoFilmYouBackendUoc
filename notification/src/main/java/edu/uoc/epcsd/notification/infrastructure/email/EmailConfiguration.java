package edu.uoc.epcsd.notification.infrastructure.email;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmailConfiguration {

  @Value("${mail.username}")
  private String username;

  @Value("${mail.password}")
  private String password;

  @Value("${mail.smtp.host}")
  private String host;

  @Value("${mail.smtp.port}")
  private String port;

  @Value("${mail.smtp.auth}")
  private boolean auth;

  @Value("${mail.smtp.starttls.enable}")
  private boolean starttls;

  @Bean
  public Message message() throws MessagingException {
    Message message = new MimeMessage(session());
    message.setFrom(new InternetAddress(username));
    return message;
  }

  public Properties properties(){
    Properties properties = new Properties();
    properties.put("mail.smtp.host", host);
    properties.put("mail.smtp.port", port);
    properties.put("mail.smtp.auth", auth);
    properties.put("mail.smtp.starttls.enable", starttls);
    return properties;
  }


  public Session session() {
    return Session.getInstance(properties(), new javax.mail.Authenticator() {
      protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication(username, password);
      }
    });
  }
}
