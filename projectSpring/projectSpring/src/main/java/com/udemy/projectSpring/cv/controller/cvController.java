package com.udemy.projectSpring.cv.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller // Retornan vistas HTML
@RequestMapping("/basePage") // Para crear rutas bases
public class cvController {

    /*
    @GetMapping("/home")
    public String index(){
        return "index";
    }

    @GetMapping("/pep")
    public String index(){
        return "pep";
    }
    */

    //@GetMapping({"/pep", "", "/home"}) // Varias rutas apuntando al mismo endpoint

    // Otra manera
    @RequestMapping (value = "/pepe", method = RequestMethod.GET)
    public String index(){
        return "pep";
    }

    @GetMapping("/home")
    public String index2(){
        return "index";
    }




    // Si no existe una ruta a buscar, por default, el servidor va a buscar el archivo index
}
