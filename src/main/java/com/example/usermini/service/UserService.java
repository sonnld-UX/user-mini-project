package com.example.usermini.service;

import com.example.usermini.dto.UserCreateForm;
import com.example.usermini.dto.UserUpdateForm;
import com.example.usermini.model.User;

import java.util.List;

public interface UserService {
    User create(UserCreateForm form);

    List<User> list();

    User getById(Long id);

    User update(Long id, UserUpdateForm form);

    void delete(Long id);
}
