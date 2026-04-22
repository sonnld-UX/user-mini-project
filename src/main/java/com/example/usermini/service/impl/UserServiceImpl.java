package com.example.usermini.service.impl;

import com.example.usermini.dto.request.UserCreateForm;
import com.example.usermini.dto.request.UserUpdateForm;
import com.example.usermini.model.User;
import com.example.usermini.repository.UserRepository;
import com.example.usermini.service.UserMailService;
import com.example.usermini.service.UserService;
import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import com.google.common.base.Preconditions;
import io.micronaut.transaction.annotation.ReadOnly;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Singleton;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

@Singleton
/**
 * Default implementation of user business operations.
 */
public class UserServiceImpl implements UserService {
    /** Shared validation message for null user id arguments. */
    private static final String USER_ID_CANNOT_BE_NULL = "User ID cannot be null";

    /** Repository for persistence operations. */
    private final UserRepository userRepository;
    /** Mail service for non-blocking user notifications. */
    private final UserMailService userMailService;

    /**
     * Creates service with required dependencies.
     *
     * @param userRepository user data repository
     * @param userMailService user mail sender service
     */
    public UserServiceImpl(UserRepository userRepository, UserMailService userMailService) {
        this.userRepository = Preconditions.checkNotNull(userRepository, "User repository cannot be null");
        this.userMailService = Preconditions.checkNotNull(userMailService, "User mail service cannot be null");
    }

    @Override
    @Transactional
    /**
     * Creates a new user after duplicate-email validation.
     *
     * @param form incoming create request
     * @return created user entity
     */
    public User create(UserCreateForm form) {
        Preconditions.checkNotNull(form, "Create form cannot be null");
        if (userRepository.existsByEmail(form.email())) {
            throw new DuplicateEmailException("Email already exists: " + form.email());
        }

        User created = userRepository.save(User.builder()
                .email(form.email().trim())
                .name(form.name().trim())
                .passwordHash(BCrypt.hashpw(form.password(), BCrypt.gensalt()))
                .build());
        userMailService.sendWelcomeMail(created);
        return created;
    }

    @Override
    @ReadOnly
    /**
     * Lists all users.
     *
     * @return all persisted users
     */
    public List<User> list() {
        return userRepository.findAll();
    }

    @Override
    @ReadOnly
    /**
     * Finds a user by id.
     *
     * @param id user id
     * @return found user
     * @throws UserNotFoundException when user does not exist
     */
    public User getById(Long id) {
        Preconditions.checkNotNull(id, USER_ID_CANNOT_BE_NULL);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    @Transactional
    /**
     * Updates an existing user and optionally replaces password hash.
     *
     * @param id target user id
     * @param form incoming update request
     * @return updated user entity
     */
    public User update(Long id, UserUpdateForm form) {
        Preconditions.checkNotNull(id, USER_ID_CANNOT_BE_NULL);
        Preconditions.checkNotNull(form, "Update form cannot be null");
        User existing = getById(id);

        if (!existing.email().equalsIgnoreCase(form.email()) && userRepository.existsByEmail(form.email())) {
            throw new DuplicateEmailException("Email already exists: " + form.email());
        }

        String passwordHash = existing.passwordHash();
        if (form.hasNewPassword()) {
            passwordHash = BCrypt.hashpw(form.password(), BCrypt.gensalt());
        }

        User updated = userRepository.update(existing.toBuilder()
                .email(form.email().trim())
                .name(form.name().trim())
                .passwordHash(passwordHash)
                .build());
        userMailService.sendProfileUpdatedMail(updated);
        return updated;
    }

    @Override
    @Transactional
    /**
     * Deletes an existing user by id.
     *
     * @param id target user id
     */
    public void delete(Long id) {
        Preconditions.checkNotNull(id, USER_ID_CANNOT_BE_NULL);
        User existing = getById(id);
        userRepository.delete(existing);
    }
}
