package com.example.usermini.service.impl;

import com.example.usermini.dto.request.UserCreateForm;
import com.example.usermini.dto.request.UserUpdateForm;
import com.example.usermini.model.User;
import com.example.usermini.repository.UserRepository;
import com.example.usermini.service.UserMailService;
import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mindrot.jbcrypt.BCrypt;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMailService userMailService;

    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(userRepository, userMailService);
    }

    @Test
    void create_shouldSaveUserWithTrimmedFieldsHashedPassword_andSendWelcomeMail() {
        UserCreateForm form = new UserCreateForm("  alice@example.com  ", "  Alice  ", "secret123");
        when(userRepository.existsByEmail(form.email())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User created = userService.create(form);

        ArgumentCaptor<User> savedUserCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(savedUserCaptor.capture());
        verify(userMailService).sendWelcomeMail(created);

        User saved = savedUserCaptor.getValue();
        assertEquals("alice@example.com", saved.email());
        assertEquals("Alice", saved.name());
        assertNotNull(saved.passwordHash());
        assertFalse(saved.passwordHash().equals("secret123"));
        assertTrue(BCrypt.checkpw("secret123", saved.passwordHash()));
        assertEquals(saved, created);
    }

    @Test
    void create_shouldThrowWhenEmailAlreadyExists() {
        UserCreateForm form = new UserCreateForm("alice@example.com", "Alice", "secret123");
        when(userRepository.existsByEmail(form.email())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> userService.create(form));

        verify(userRepository, never()).save(any(User.class));
        verify(userMailService, never()).sendWelcomeMail(any(User.class));
    }

    @Test
    void list_shouldReturnAllUsersFromRepository() {
        List<User> expected = List.of(
                user(1L, "alice@example.com", "Alice", "hash1"),
                user(2L, "bob@example.com", "Bob", "hash2")
        );
        when(userRepository.findAll()).thenReturn(expected);

        List<User> actual = userService.list();

        assertEquals(expected, actual);
        verify(userRepository).findAll();
    }

    @Test
    void getById_shouldReturnUserWhenExists() {
        User expected = user(10L, "john@example.com", "John", "hash");
        when(userRepository.findById(10L)).thenReturn(Optional.of(expected));

        User actual = userService.getById(10L);

        assertEquals(expected, actual);
    }

    @Test
    void getById_shouldThrowWhenUserDoesNotExist() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getById(99L));
    }

    @Test
    void update_shouldChangeProfileKeepExistingPassword_whenNoNewPassword() {
        User existing = user(5L, "old@example.com", "Old Name", "existingHash");
        UserUpdateForm form = new UserUpdateForm("  new@example.com  ", "  New Name  ", null);
        when(userRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(userRepository.existsByEmail(form.email())).thenReturn(false);
        when(userRepository.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User updated = userService.update(5L, form);

        ArgumentCaptor<User> updatedCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).update(updatedCaptor.capture());
        verify(userMailService).sendProfileUpdatedMail(updated);

        User saved = updatedCaptor.getValue();
        assertEquals("new@example.com", saved.email());
        assertEquals("New Name", saved.name());
        assertEquals("existingHash", saved.passwordHash());
        assertEquals(saved, updated);
    }

    @Test
    void update_shouldHashAndReplacePassword_whenNewPasswordProvided() {
        User existing = user(6L, "john@example.com", "John", "oldHash");
        UserUpdateForm form = new UserUpdateForm("john@example.com", "John", "newSecret1");
        when(userRepository.findById(6L)).thenReturn(Optional.of(existing));
        when(userRepository.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User updated = userService.update(6L, form);

        assertTrue(BCrypt.checkpw("newSecret1", updated.passwordHash()));
        assertFalse(updated.passwordHash().equals("oldHash"));
        verify(userMailService).sendProfileUpdatedMail(updated);
    }

    @Test
    void update_shouldThrowWhenChangingToExistingEmail() {
        User existing = user(7L, "old@example.com", "Old", "hash");
        UserUpdateForm form = new UserUpdateForm("new@example.com", "Name", null);
        when(userRepository.findById(7L)).thenReturn(Optional.of(existing));
        when(userRepository.existsByEmail(form.email())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> userService.update(7L, form));

        verify(userRepository, never()).update(any(User.class));
        verify(userMailService, never()).sendProfileUpdatedMail(any(User.class));
    }

    @Test
    void delete_shouldRemoveExistingUser() {
        User existing = user(8L, "del@example.com", "Delete Me", "hash");
        when(userRepository.findById(8L)).thenReturn(Optional.of(existing));

        userService.delete(8L);

        verify(userRepository).delete(existing);
    }

    private static User user(Long id, String email, String name, String passwordHash) {
        LocalDateTime now = LocalDateTime.now();
        return User.builder()
                .id(id)
                .email(email)
                .name(name)
                .passwordHash(passwordHash)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }
}
