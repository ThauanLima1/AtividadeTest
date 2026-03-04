package com.example.calculator;

import java.util.Stack;
@org.springframework.stereotype.Service

public class Service {

    public static double avaliarRPN(String[] tokens) {
        Stack<Double> pilha = new Stack<>();
        for (String token : tokens) {
            switch (token) {
                case "+":
                    pilha.push(pilha.pop() + pilha.pop());
                    break;
                case "-":
                    double b = pilha.pop();
                    double a = pilha.pop();
                    pilha.push(a - b);
                    break;
                case "*":
                    pilha.push(pilha.pop() * pilha.pop());
                    break;
                case "/":
                    double divisor = pilha.pop();
                    double dividendo = pilha.pop();

                    if (divisor == 0.0) {
                        throw new ArithmeticException("Divisão por zero não permitida");
                    }

                    pilha.push(dividendo / divisor);
                    break;
                default:
                    pilha.push(Double.parseDouble(token));
            }
        }
        return pilha.pop();
    }
}

