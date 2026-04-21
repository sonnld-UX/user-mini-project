package com.example.usermini.service.impl;

import com.example.usermini.dto.UserCreateForm;
import com.example.usermini.dto.UserUpdateForm;
import com.example.usermini.model.User;
import com.example.usermini.repository.UserRepository;
import com.example.usermini.service.UserMailService;
import com.example.usermini.service.UserService;
import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import io.micronaut.transaction.annotation.ReadOnly;
import io.micronaut.transaction.annotation.Transactional;
import jakarta.inject.Singleton;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

@Singleton
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMailService userMailService;

    public UserServiceImpl(UserRepository userRepository, UserMailService userMailService) {
        this.userRepository = userRepository;
        this.userMailService = userMailService;
    }

    @Override
    @Transactional
    public User create(UserCreateForm form) {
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
    public List<User> list() {
        return userRepository.findAll();
    }

    @Override
    @ReadOnly
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    @Transactional
    public User update(Long id, UserUpdateForm form) {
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
    public void delete(Long id) {
        User existing = getById(id);
        userRepository.delete(existing);
    }
}
