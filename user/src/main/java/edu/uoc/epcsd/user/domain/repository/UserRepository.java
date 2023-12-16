package edu.uoc.epcsd.user.domain.repository;


import edu.uoc.epcsd.user.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findAllUsers();

    Optional<User> findUserById(Long id);

    Long createUser(User user);

	Optional<User> findUserByEmail(String username);

    void save(User user);

    void updateUser(User user);
}
