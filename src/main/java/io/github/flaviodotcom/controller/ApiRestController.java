package io.github.flaviodotcom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiRestController {

    @GetMapping(path = "/messages")
    public String getUserByOffset() {
        return "{}";
    }

}