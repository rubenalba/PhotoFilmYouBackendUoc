package edu.uoc.epcsd.user.domain.service;

import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import edu.uoc.epcsd.user.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import java.util.UUID;
import edu.uoc.epcsd.user.infrastructure.email.EmailService;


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

        
        

        // Verifica si se encontró un usuario con el nombre de usuario y si la contraseña coincide
        if (user != null && isPasswordValid(user, password)) {
            return user; // Autenticación exitosa
        }

        return null; // La autenticación falló
    }

    private boolean isPasswordValid(User user, String password) {
        return user.getPassword().equals(password);
    }

    public void resetPassword(String email) {
    	Optional<User> userOptional = userRepository.findUserByEmail(email);

    	if (userOptional.isPresent()) {
    	    User user = userOptional.get();
	        if (user != null) {   // Verifica si se encontró un usuario con el email
	           log.trace("reseteando password...");
	           String newPassword = UUID.randomUUID().toString().substring(0, 8); // Genera contraseña aleatoria de longitud 8
	           user.setPassword(newPassword);
	           userRepository.save(user);
	           System.out.println("newPassword");
	            //envio por mail
	            String subject = "photoFilmYou user updated";
	            String body = "Your new key is: "+newPassword;
                emailService.send(body,subject, user.getEmail());
	            log.info("Email has been sent to user " + user.getEmail());
	        }
        }else {
        	// Manejar el caso en el que no se encuentra ningún usuario con el correo electrónico proporcionado.
            log.warn("No user found with email: {}", email);
        }
    }

    public User updateUserData(String email, String fullName,String phoneNumber, String address) {
        Optional<User> userOptional = userRepository.findUserByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            log.trace("actualizando datos usuario: "+user.getEmail());
            user.setFullName(fullName);
            user.setPhoneNumber(phoneNumber);
            user.setAddress(address);
            System.out.println("Usuario actualizado");
            userRepository.save(user);
            return user;
        }else {
            // Manejar el caso en el que no se encuentra ningún usuario con el correo electrónico proporcionado.
            log.warn("No user found with email: {}", email);
            return null;
        }
    }

    public User updateUserPassword(String email, String password, String newPassword) {
        Optional<User> userOptional = userRepository.findUserByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user != null && isPasswordValid(user,password)) {   // Verifica si la pass es correcta
                log.trace("actualizando contraseña usuario: "+user.getEmail());
                user.setPassword(newPassword);
                System.out.println("Usuario actualizado");
                userRepository.save(user);
                return user;
            }else {  // la contraseña no es correcta
                log.warn("contraseña incorrecta");
                return null;
            }
        }else {
            // Manejar el caso en el que no se encuentra ningún usuario con el correo electrónico proporcionado.
            log.warn("No user found with email: {}", email);
            return null;
        }
    }
}
