package com.example.calculator;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calc")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class Controller {

    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    @GetMapping("/expressao")
    public double expressao(@RequestParam String expressao) {
        String[] tokens = ShuntingYard.converterParaRPN(expressao);
        return Service.avaliarRPN(tokens);
    }
}


