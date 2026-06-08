package com.udemy.projectSpring.cv.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udemy.projectSpring.cv.model.persona;

@RestController
@RequestMapping("/API")
public class cvAPIController {

    @GetMapping("/person")
    public persona getPerson(){
        return new persona("Juan", "Lopez", "Maestro");
    }
}
