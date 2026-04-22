package com.example.usermini.service.impl;

import com.example.usermini.model.User;
import com.example.usermini.service.UserMailService;
import io.micronaut.email.Email;
import io.micronaut.email.EmailSender;
import io.micronaut.scheduling.annotation.Async;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class UserMailServiceImpl implements UserMailService {

    private static final Logger LOG = LoggerFactory.getLogger(UserMailServiceImpl.class);

    private final EmailSender<?, ?> emailSender;

    public UserMailServiceImpl(EmailSender<?, ?> emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    @Async
    public void sendWelcomeMail(User user) {
        try {
            Email.Builder email = Email.builder()
                    .from("no-reply@user-mini.local")
                    .to(user.email())
                    .subject("Welcome to User Mini Project")
                    .body("Hi " + user.name() + ", your account has been created.");
            emailSender.send(email);
        } catch (Exception e) {
            LOG.warn("Failed to send welcome email to {}", user.email(), e);
        }
    }

    @Override
    @Async
    public void sendProfileUpdatedMail(User user) {
        try {
            Email.Builder email = Email.builder()
                    .from("no-reply@user-mini.local")
                    .to(user.email())
                    .subject("Your profile has been updated")
                    .body("Hi " + user.name() + ", your account information was updated.");
            emailSender.send(email);
        } catch (Exception e) {
            LOG.warn("Failed to send profile-updated email to {}", user.email(), e);
        }
    }
}
