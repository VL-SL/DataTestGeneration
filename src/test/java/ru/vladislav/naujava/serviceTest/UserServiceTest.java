package ru.vladislav.naujava.serviceTest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.vladislav.naujava.entity.Role;
import ru.vladislav.naujava.entity.User;
import ru.vladislav.naujava.repository.UserRepository;
import ru.vladislav.naujava.service.UserService;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void getUserByUsername_UserExists_ReturnsUser() {
        User expectedUser = new User();
        expectedUser.setUsername("testuser");
        expectedUser.setPassword("encodedPassword");

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(expectedUser));

        Optional<User> result = userService.getUserByUsername("testuser");

        assertTrue(result.isPresent());
        assertEquals("testuser", result.get().getUsername());
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    void getUserByUsername_UserNotExists_ReturnsEmpty() {
        when(userRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());

        Optional<User> result = userService.getUserByUsername("nonexistent");

        assertFalse(result.isPresent());
        verify(userRepository, times(1)).findByUsername("nonexistent");
    }

    @Test
    void addUser_ValidUser_ReturnsSavedUser() {
        User userToSave = new User();
        userToSave.setUsername("newuser");
        userToSave.setPassword("plainPassword");
        userToSave.setEmail("test@example.com");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername("newuser");
        savedUser.setPassword("encodedPassword");
        savedUser.setRoles(Arrays.asList(Role.USER));

        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.addUser(userToSave);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("newuser", result.getUsername());
        assertEquals("encodedPassword", result.getPassword());
        assertTrue(result.getRoles().contains(Role.USER));

        verify(userRepository, times(1)).existsByUsername("newuser");
        verify(passwordEncoder, times(1)).encode("plainPassword");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void addUser_UserAlreadyExists_ThrowsException() {
        User existingUser = new User();
        existingUser.setUsername("existinguser");

        when(userRepository.existsByUsername("existinguser")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.addUser(existingUser)
        );

        assertEquals("Пользователь с именем existinguser уже существует", exception.getMessage());
        verify(userRepository, times(1)).existsByUsername("existinguser");
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void userExists_UserExists_ReturnsTrue() {
        when(userRepository.existsByUsername("existinguser")).thenReturn(true);

        boolean result = userService.userExists("existinguser");

        assertTrue(result);
        verify(userRepository, times(1)).existsByUsername("existinguser");
    }

    @Test
    void userExists_UserNotExists_ReturnsFalse() {
        when(userRepository.existsByUsername("nonexistent")).thenReturn(false);

        boolean result = userService.userExists("nonexistent");

        assertFalse(result);
        verify(userRepository, times(1)).existsByUsername("nonexistent");
    }

    @Test
    void addUser_NullUsername_ThrowsException() {
        User userWithNullUsername = new User();
        userWithNullUsername.setUsername(null);

        assertThrows(IllegalArgumentException.class, () -> userService.addUser(userWithNullUsername));

        verify(userRepository, never()).existsByUsername(any());
        verify(passwordEncoder, never()).encode(any());
        verify(userRepository, never()).save(any(User.class));
    }
}