package edu.uoc.epcsd.user.unitTests;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.SpringDataUserRepository;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.UserEntity;
import edu.uoc.epcsd.user.infrastructure.repository.jpa.UserRepositoryImpl;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

public class UserRepositoryUnitTest {


    private SpringDataUserRepository jpaRepository = mock(SpringDataUserRepository.class);

    private UserRepositoryImpl userRepository = new UserRepositoryImpl(jpaRepository);

    UserEntity userEntity = UserEntity.builder()
        .id(1L)
        .fullName("Test")
        .role("user")
        .phoneNumber("66666")
        .email("test@test.com")
        .password("1234")
        .build();

    @Test
    public void testFindAllUsers() {
        when(jpaRepository.findAllUsers()).thenReturn(List.of(userEntity));

        List<User> users = userRepository.findAllUsers();

        verify(jpaRepository, times(1)).findAllUsers();
        assertTrue(users.size() == 1);
    }

    @Test
    public void testFindUserById() {
        Long userId = 1L;
        UserEntity userEntity = new UserEntity();
        when(jpaRepository.findById(userId)).thenReturn(Optional.of(userEntity));

        Optional<User> userOptional = userRepository.findUserById(userId);

        verify(jpaRepository, times(1)).findById(userId);
        assertTrue(userOptional.isPresent());
    }

    @Test
    public void testCreateUser() {
        User user = User.builder()
            .id(1L)
            .fullName("Test")
            .role("user")
            .phoneNumber("66666")
            .email("test@test.com")
            .password("1234")
            .build();

        when(jpaRepository.save(userEntity)).thenReturn(userEntity);

        Long userId = userRepository.createUser(user);

        verify(jpaRepository, times(1)).save(userEntity);
        assertTrue(userId == 1L);
    }

    @Test
    public void testFindUserByEmail() {
        when(jpaRepository.findTopByEmail(userEntity.getEmail())).thenReturn(Optional.of(userEntity));

        Optional<User> userOptional = userRepository.findUserByEmail(userEntity.getEmail());

        verify(jpaRepository, times(1)).findTopByEmail(userEntity.getEmail());
        assertTrue(userOptional.isPresent());
    }

    @Test
    public void testSave() {
        User user = new User();
        UserEntity userEntity = UserEntity.fromDomain(user);
        when(jpaRepository.save(any(UserEntity.class))).thenReturn(userEntity);

        User savedUser = userRepository.save(user);

        verify(jpaRepository, times(1)).save(any(UserEntity.class));
        assertEquals(user, savedUser);
    }
}
