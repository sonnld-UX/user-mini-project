package com.example.usermini.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.net.URI;

@Controller
public class HomeController {
    @Get("/")
    public HttpResponse<?> index() {
        return HttpResponse.seeOther(URI.create("/users"));
    }
}
