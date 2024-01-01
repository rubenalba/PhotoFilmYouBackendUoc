package edu.uoc.epcsd.user.unitTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import edu.uoc.epcsd.user.domain.Alert;
import edu.uoc.epcsd.user.domain.repository.AlertRepository;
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

    @Mock
    private AlertRepository alertRepository;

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

    @Test
    public void testDeleteUsers() {
        // Arrange
        Long idAdministrator = 1L;
        List<Long> usersId = List.of(2L, 3L);

        User admin = new User();
        admin.setId(idAdministrator);
        admin.setRole("admin");

        User user = new User();
        user.setId(8L);
        user.setRole("user");


        Alert alert = new Alert();
        alert.setId(1L);
        Alert alert2 = new Alert();
        alert.setId(2L);

        when(userRepository.findUserById(idAdministrator)).thenReturn(Optional.of(admin));

        List<Alert> alerts = List.of(alert, alert2);
        when(alertRepository.findAlertsByUserIds(usersId)).thenReturn(alerts);

        List<User> usersToDelete = List.of(user);
        when(userRepository.findUsersById(usersId)).thenReturn(Optional.of(usersToDelete));

        // Act
        boolean result = userService.deleteUsers(idAdministrator, usersId);

        // Assert
        assertTrue(result);
        verify(alertRepository, times(1)).deleteAlerts(anyList());
        verify(userRepository, times(1)).deleteUsers(anyList());
    }

}
