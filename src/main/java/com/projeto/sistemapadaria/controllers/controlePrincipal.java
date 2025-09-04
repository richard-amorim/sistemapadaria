package com.projeto.sistemapadaria.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class controlePrincipal {

    @GetMapping("/administrador")
    public String acessPrincipal() {
        return "administrador/home";
    }



}
