package edu.uoc.epcsd.user.unitTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.uoc.epcsd.user.domain.service.UserService;
import edu.uoc.epcsd.user.domain.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import edu.uoc.epcsd.user.domain.User;
import edu.uoc.epcsd.user.domain.repository.UserRepository;

public class UserServiceUnitTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void testFindAllUsers() {
        // Simulte new users
        List<User> userList = new ArrayList<>();
        User user1 = User.builder()
                .id(1L)
                .fullName("User 1")
                .email("user1@email.com")
                .password("password1")
                .phoneNumber("666661")
                .build();
        userList.add(user1);

        User user2 = User.builder()
                .id(2L)
                .fullName("User 2")
                .email("user2@email.com")
                .password("password2")
                .phoneNumber("666662")
                .build();
        userList.add(user2);

        // Simulate repository to return created 2 users
        when(userRepository.findAllUsers()).thenReturn(userList);

        // Call service method
        List<User> result = userService.findAllUsers();

        // Verify result of service with simulated repository
        assertEquals(2, result.size());
        assertEquals("User 1", result.get(0).getFullName());
        assertEquals("user2@email.com", result.get(1).getEmail());
    }

    @Test
    public void testFindUserById() {
        // Simulate id of user to find
        long userId = 1L;

        // Simulate user to find
        User user1 = User.builder()
                .id(1L)
                .fullName("User 1")
                .email("user1@email.com")
                .password("password1")
                .phoneNumber("666661")
                .build();

        // Simulate repository function to return created user1
        when(userRepository.findUserById(userId)).thenReturn(Optional.of(user1));

        // Call method of service
        Optional<User> result = userService.findUserById(userId);

        // Verify result of service with simulated repository
        assertEquals("User 1", result.get().getFullName());
        assertEquals("password1", result.get().getPassword());
    }

    @Test
    public void testCreateUser() {

        // Simulate id of user to find
        long userId = 1L;
        // Simulate new user to create
        User user1 = User.builder()
                .id(1L)
                .fullName("User 1")
                .email("user1@email.com")
                .password("password1")
                .phoneNumber("666661")
                .build();

        // Simulate repository function to return created user1
        when(userRepository.findUserById(userId)).thenReturn(Optional.of(user1));

        // Call method of service
        userService.createUser(user1);
        Optional<User> result = userService.findUserById(userId);

        // Verify result of service with simulated repository
        assertEquals("User 1", result.get().getFullName());
        assertEquals("user1@email.com", result.get().getEmail());
    }



}
