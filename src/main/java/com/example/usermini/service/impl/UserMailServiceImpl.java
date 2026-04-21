package com.example.usermini.service.impl;

import com.example.usermini.model.User;
import com.example.usermini.service.UserMailService;
import io.micronaut.email.Email;
import io.micronaut.email.EmailSender;
import jakarta.inject.Singleton;

@Singleton
public class UserMailServiceImpl implements UserMailService {

    private final EmailSender<?, ?> emailSender;

    public UserMailServiceImpl(EmailSender<?, ?> emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    public void sendWelcomeMail(User user) {
        Email.Builder email = Email.builder()
                .from("no-reply@user-mini.local")
                .to(user.email())
                .subject("Welcome to User Mini Project")
                .body("Hi " + user.name() + ", your account has been created.");
        emailSender.send(email);
    }

    @Override
    public void sendProfileUpdatedMail(User user) {
        Email.Builder email = Email.builder()
                .from("no-reply@user-mini.local")
                .to(user.email())
                .subject("Your profile has been updated")
                .body("Hi " + user.name() + ", your account information was updated.");
        emailSender.send(email);
    }
}
