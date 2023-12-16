package edu.uoc.epcsd.user.domain.service;

import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import edu.uoc.epcsd.user.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import java.util.UUID;
import edu.uoc.epcsd.user.infrastructure.email.EmailService;
import org.springframework.web.server.ResponseStatusException;


@Log4j2
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AlertRepository alertRepository;

    private final EmailService emailService;


    public List<User> findAllUsers() {
        return userRepository.findAllUsers();
    }

    public Optional<User> findUserById(Long id) {
        return userRepository.findUserById(id);
    }

    public Long createUser(User user) {
        return userRepository.createUser(user);
    }

    public Set<User> getUsersToAlert(Long productId, LocalDate availableOnDate) {
        return alertRepository.findAlertsByProductAndDate(productId, availableOnDate).stream().collect(Collectors.toList())
                .stream().map(alert -> userRepository.findUserById(alert.getUserId()).get()).collect(Collectors.toSet());
    }
    
    public User authenticateUser(String username, String password) {

    	User user = userRepository.findUserByEmail(username).get();

        if(user == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found. ");
        }else if(!(isPasswordValid(user, password))){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong password. ");
        }else{ // Verifica que se encontró un usuario con el email del usuario y que la contraseña coincide
            return user; // Autenticación exitosa
        }

    }

    private boolean isPasswordValid(User user, String password) {
        return user.getPassword().equals(password);
    }

    public void resetPassword(String email) {
    	Optional<User> userOptional = userRepository.findUserByEmail(email);

    	if (userOptional.isPresent()) {
    	    User user = userOptional.get();
	        if (user != null) {
	           log.trace("reseteando password...");
	           String newPassword = UUID.randomUUID().toString().substring(0, 8);
	           user.setPassword(newPassword);
	           userRepository.save(user);
	           System.out.println("newPassword");
               SendEmail(newPassword, user);
            }
        }else {
            log.warn("No user found with email: {}", email);
        }
    }

    private void SendEmail(String newPassword, User user) {
        String subject = "photoFilmYou user updated";
        String body = "Your new key is: "+ newPassword;
        emailService.send(body,subject, user.getEmail());
        log.info("Email has been sent to user " + user.getEmail());
    }

    public void updateUser(User user) {
      userRepository.updateUser(user);
    }

    public void updateUserPassword(Long id, String password, String newPassword) {
        Optional<User> userOptional = findUserById(id);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (isPasswordValid(user,password)) {
                log.trace("actualizando contraseña usuario: "+user.getEmail());
                user.setPassword(newPassword);
                userRepository.save(user);
            }else {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong password. ");
            }
        }else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found. ");
        }
    }
}
