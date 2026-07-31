package com.example.primeiraaulaspringboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Essa classe vai ser
 */
@RestController
public class HelloWorldController {
    @GetMapping
    public String inicio(){
        return "Aplicação Spring Boot"
    }

    //Esse metodo vai ser responsavel pela requisição
    //GET do nosso SpringBoot
    //O /olaMundo precisa ser digitado no navegador como
    //
    @GetMapping("/olaMundo")
    public String helloWolrd(){
        return "Olá mundo, eu sou uma aplicação Spring Boot";
    }
}
