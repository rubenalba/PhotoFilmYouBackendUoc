package edu.uoc.epcsd.user.infrastructure.repository.jpa;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataUserRepository extends JpaRepository<UserEntity, Long> {

    @Query(value = "select u from User u where u.role !='admin'")
    List<UserEntity> findAllUsers();

    Optional<UserEntity> findTopByEmail(String username);
}
