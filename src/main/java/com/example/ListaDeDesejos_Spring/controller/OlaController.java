package com.example.ListaDeDesejos_Spring.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController // Indica que esta classe é um controlador REST
public class OlaController {

    @GetMapping("/bemvindo") // Mapeia requisições GET para o endpoint /bemvindo
    public String bemVindo() {
        return " Bem vindo sua lista de desejos está aqui! ";
    }
   
    // o controller é responsável por lidar com as requisições HTTP e retornar respostas apropriadas.
    // Neste caso, ele responde a uma requisição GET com uma mensagem de boas-vindas.
    

    
}
