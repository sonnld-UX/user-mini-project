package com.example.usermini.dto.map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class UserViewModelMapper {
    /** Utility class; not meant to be instantiated. */
    private UserViewModelMapper() {
    }

    /**
     * Builds model for create-user form page.
     *
     * @param email pre-filled email value
     * @param name pre-filled name value
     * @param errors validation or business errors
     * @return map consumed by create JTE template
     */
    public static Map<String, Object> create(String email, String name, List<String> errors) {
        Map<String, Object> model = new HashMap<>();
        model.put("email", email);
        model.put("name", name);
        model.put("errors", errors);
        return model;
    }

    /**
     * Builds model for edit-user form page.
     *
     * @param id target user id
     * @param email pre-filled email value
     * @param name pre-filled name value
     * @param errors validation or business errors
     * @return map consumed by edit JTE template
     */
    public static Map<String, Object> edit(Long id, String email, String name, List<String> errors) {
        Map<String, Object> model = new HashMap<>();
        model.put("id", id);
        model.put("email", email);
        model.put("name", name);
        model.put("errors", errors);
        return model;
    }
}
