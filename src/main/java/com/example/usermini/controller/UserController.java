package com.example.usermini.controller;

import com.example.usermini.dto.map.UserViewModelMapper;
import com.example.usermini.dto.request.UserCreateForm;
import com.example.usermini.dto.request.UserUpdateForm;
import com.example.usermini.service.UserService;
import com.google.common.base.Preconditions;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.micronaut.views.View;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller("/users")
public class UserController {
    /** Service responsible for user business operations. */
    private final UserService userService;

    /**
     * Creates a controller with required service dependency.
     *
     * @param userService user service bean
     */
    public UserController(UserService userService) {
        this.userService = Preconditions.checkNotNull(userService, "User service cannot be null");
    }

    /**
     * Renders user listing page and optional flash messages.
     *
     * @param success success message from redirect query
     * @param error error message from redirect query
     * @return view model for list template
     */
    @Get
    @View("users/list.jte")
    public Map<String, Object> list(@QueryValue Optional<String> success, @QueryValue Optional<String> error) {
        Map<String, Object> model = new HashMap<>();
        model.put("users", userService.list());
        model.put("success", success.orElse(""));
        model.put("error", error.orElse(""));
        return model;
    }

    /**
     * Renders create form with empty initial values.
     *
     * @return view model for create template
     */
    @Get("/create")
    @View("users/create.jte")
    public Map<String, Object> createForm() {
        return UserViewModelMapper.create("", "", java.util.Collections.emptyList());
    }

    /**
     * Creates a user from validated form input.
     *
     * @param form validated create form
     * @return redirect response to list page with success message
     */
    @Post("/create")
    @Consumes(MediaType.APPLICATION_JSON)
    @View("users/create.jte")
    public HttpResponse<?> create(
            @Body @Valid UserCreateForm form) {
        userService.create(form);
        return HttpResponse.seeOther(URI.create("/users?success=User+created+successfully"));
    }

    /**
     * Renders edit form for an existing user.
     *
     * @param id target user id
     * @return view model for edit template
     */
    @Get("/edit/{id}")
    @View("users/edit.jte")
    public Map<String, Object> editForm(@PathVariable Long id) {
        Preconditions.checkNotNull(id, "ID cannot be null");
        var user = userService.getById(id);
        return UserViewModelMapper.edit(user.id(), user.email(), user.name(), java.util.Collections.emptyList());
    }

    /**
     * Updates user information from validated form input.
     *
     * @param id target user id
     * @param form validated update form
     * @return redirect response to list page with success message
     */
    @Post("/edit/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @View("users/edit.jte")
    public HttpResponse<?> edit(
            @PathVariable Long id,
            @Body @Valid UserUpdateForm form) {
        Preconditions.checkNotNull(id, "ID cannot be null");
        userService.update(id, form);
        return HttpResponse.seeOther(URI.create("/users?success=User+updated+successfully"));
    }

    /**
     * Deletes an existing user.
     *
     * @param id target user id
     * @return redirect response to list page with success message
     */
    @Post("/delete/{id}")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public HttpResponse<?> delete(@PathVariable Long id) {
        Preconditions.checkNotNull(id, "ID cannot be null");
        userService.delete(id);
        return HttpResponse.seeOther(URI.create("/users?success=User+deleted+successfully"));
    }

}
