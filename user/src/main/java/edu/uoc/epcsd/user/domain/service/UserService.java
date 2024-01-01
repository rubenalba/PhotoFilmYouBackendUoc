package edu.uoc.epcsd.user.domain.service;

import edu.uoc.epcsd.user.domain.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.validation.constraints.NotNull;

public interface UserService {

    List<User> findAllUsers();

    Optional<User> findUserById(Long id);

    Set<User> getUsersToAlert(Long productId, LocalDate availableOnDate);

    Long createUser(User user);
    
    User authenticateUser(@NotNull String username, @NotNull String password);

    void resetPassword(String email);

    User updateUserData(@NotNull Long id, @NotNull String fullname, @NotNull String phoneNumber, @NotNull String address);

    User updateUserPassword(@NotNull Long id, @NotNull String password, @NotNull String newPassword) throws Exception;

    boolean deleteUsers(Long idAdministrator, List<Long> ids);
}
