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

@Log4j2
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final AlertRepository alertRepository;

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
}
