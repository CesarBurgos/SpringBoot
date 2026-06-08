package com.udemy.projectSpring.cv.controller;

import com.udemy.projectSpring.cv.model.persona;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller // Enviar HTML
@RequestMapping("/data") // Ruta
public class cvSendData {
    @GetMapping("/index")
    public String index(Model model){
        // Enviando datos a HTML
        model.addAttribute("data", "jose");
        return "pageData";
    }

    @GetMapping("/indexV2")
    public String index(ModelMap model){
        // Enviando datos a HTML
        model.addAttribute("data", "jose");
        return "pageData";
    }

    @GetMapping("/indexV3")
    public String index(Map<String, Object> model){
        // Enviando datos a HTML
        model.put("data", "jose");
        return "pageData";
    }

    @GetMapping("/indexV4")
    public String indexV4(Model model){
        persona person = new persona("Pablito", "lopez", "dev");
        // Enviando datos a HTML
        model.addAttribute("dataPerson", person);
        return "pageData2";
    }
}
