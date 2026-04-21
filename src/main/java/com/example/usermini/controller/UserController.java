package com.example.usermini.controller;

import com.example.usermini.dto.UserCreateForm;
import com.example.usermini.dto.UserUpdateForm;
import com.example.usermini.service.UserService;
import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.micronaut.views.View;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import java.net.URI;
import java.util.*;

@Controller("/users")
public class UserController {

    private final UserService userService;
    private final Validator validator;

    public UserController(UserService userService, Validator validator) {
        this.userService = userService;
        this.validator = validator;
    }

    @Get
    @View("users/list.jte")
    public Map<String, Object> list(@QueryValue Optional<String> success) {
        Map<String, Object> model = new HashMap<>();
        model.put("users", userService.list());
        model.put("success", success.orElse(""));
        return model;
    }

    @Get("/create")
    @View("users/create.jte")
    public Map<String, Object> createForm() {
        return createViewModel("", "", Collections.emptyList());
    }

    @Post("/create")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @View("users/create.jte")
    public Object create(
            @Body("email") String email,
            @Body("name") String name,
            @Body("password") String password) {
        UserCreateForm form = new UserCreateForm(emptyToBlank(email), emptyToBlank(name), emptyToBlank(password));
        List<String> errors = validate(form);
        if (!errors.isEmpty()) {
            return createViewModel(form.email(), form.name(), errors);
        }

        try {
            userService.create(form);
            return HttpResponse.seeOther(URI.create("/users?success=User+created+successfully"));
        } catch (DuplicateEmailException e) {
            return createViewModel(form.email(), form.name(), List.of(e.getMessage()));
        }
    }

    @Get("/edit/{id}")
    @View("users/edit.jte")
    public Map<String, Object> editForm(@PathVariable Long id) {
        var user = userService.getById(id);
        return editViewModel(user.id(), user.email(), user.name(), Collections.emptyList());
    }

    @Post("/edit/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @View("users/edit.jte")
    public Object edit(
            @PathVariable Long id,
            @Body("email") String email,
            @Body("name") String name,
            @Body("password") String password) {
        UserUpdateForm form = new UserUpdateForm(emptyToBlank(email), emptyToBlank(name), emptyToBlank(password));
        List<String> errors = validate(form);
        if (!errors.isEmpty()) {
            return editViewModel(id, form.email(), form.name(), errors);
        }

        try {
            userService.update(id, form);
            return HttpResponse.seeOther(URI.create("/users?success=User+updated+successfully"));
        } catch (DuplicateEmailException | UserNotFoundException e) {
            return editViewModel(id, form.email(), form.name(), List.of(e.getMessage()));
        }
    }

    @Post("/delete/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public HttpResponse<?> delete(@PathVariable Long id) {
        userService.delete(id);
        return HttpResponse.seeOther(URI.create("/users?success=User+deleted+successfully"));
    }

    private List<String> validate(UserCreateForm form) {
        Set<ConstraintViolation<UserCreateForm>> violations = validator.validate(form);
        return violations.stream().map(ConstraintViolation::getMessage).toList();
    }

    private List<String> validate(UserUpdateForm form) {
        Set<ConstraintViolation<UserUpdateForm>> violations = validator.validate(form);
        return violations.stream().map(ConstraintViolation::getMessage).toList();
    }

    private Map<String, Object> createViewModel(String email, String name, List<String> errors) {
        Map<String, Object> model = new HashMap<>();
        model.put("email", email);
        model.put("name", name);
        model.put("errors", errors);
        return model;
    }

    private Map<String, Object> editViewModel(Long id, String email, String name, List<String> errors) {
        Map<String, Object> model = new HashMap<>();
        model.put("id", id);
        model.put("email", email);
        model.put("name", name);
        model.put("errors", errors);
        return model;
    }

    private String emptyToBlank(String input) {
        return input == null ? "" : input.trim();
    }
}
