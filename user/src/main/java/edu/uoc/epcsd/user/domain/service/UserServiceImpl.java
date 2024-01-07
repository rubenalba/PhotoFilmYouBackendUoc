package edu.uoc.epcsd.user.domain.service;

import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
import edu.uoc.epcsd.user.domain.repository.UserRepository;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.AlertEntity;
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
        Optional<User> existingUser= this.findUserByEmail(user.getEmail());
        if(existingUser.isPresent()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists ");
        }
    return userRepository.createUser(user);
    }

    public Optional<User> findUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    public Set<User> getUsersToAlert(Long productId, LocalDate availableOnDate) {
        return alertRepository.findAlertsByProductAndDate(productId, availableOnDate).stream().collect(Collectors.toList())
                .stream().map(alert -> userRepository.findUserById(alert.getUserId()).get()).collect(Collectors.toSet());
    }
    
    public User authenticateUser(String email, String password) {

        Optional<User> existingUser= this.findUserByEmail(email);

        if(existingUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found. ");
        }else if(!(isPasswordValid(existingUser.get(), password))){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong password. ");
        }else{ // Verifica que se encontró un usuario con el email del usuario y que la contraseña coincide
            return existingUser.get(); // Autenticación exitosa
        }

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

    public User updateUserData(Long id, String fullName,String phoneNumber, String address) {
        Optional<User> userOptional = findUserById(id);;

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
            log.warn("No user found with id: {}", id);
            return null;
        }
    }

    public User updateUserPassword(Long id, String password, String newPassword) throws Exception {
        Optional<User> userOptional = findUserById(id);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user != null && isPasswordValid(user,password)) {   // Verifica si la pass es correcta
                log.trace("actualizando contraseña usuario: "+user.getEmail());
                user.setPassword(newPassword);
                userRepository.save(user);
                return user;
            }else {  // la contraseña no es correcta
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong password. ");

            }
        }else {
            // Manejar el caso en el que no se encuentra ningún usuario con el correo electrónico proporcionado.
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found. ");

        }
    }

    @Override
    public boolean deleteUsers(Long idAdministrator, List<Long> usersId) {
        Optional<User> user = userRepository.findUserById(idAdministrator);
        if(user.isPresent()){
            if(user.get().getRole().equals("admin")){
                List<Alert> alerts = alertRepository.findAlertsByUserIds(usersId);
                if(!alerts.isEmpty()){
                    alertRepository.deleteAlerts(alerts.stream().map(AlertEntity::fromDomain).collect(Collectors.toList()));
                }
                Optional<List<User>> users = userRepository.findUsersById(usersId);
                if(users.isPresent()){
                    userRepository.deleteUsers(users.get().stream().map(User::getId).collect(Collectors.toList()));
                }
                return true;
            }
        }
        return false;
    }
}
