package com.example.usermini.service;

import com.example.usermini.model.User;

public interface UserMailService {
    void sendWelcomeMail(User user);

    void sendProfileUpdatedMail(User user);
}
