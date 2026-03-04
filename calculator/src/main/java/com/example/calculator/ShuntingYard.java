package com.example.calculator;

import java.util.*;

public class ShuntingYard {

    public static String[] converterParaRPN(String expressao) {
        Stack<String> operadores = new Stack<>();
        List<String> saida = new ArrayList<>();

        StringTokenizer tokenizer = new StringTokenizer(expressao, "+-*/()", true);

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken().trim();
            if (token.isEmpty()) continue;

            if (token.matches("\\d+")) {
                saida.add(token);
            } else if ("+-*/".contains(token)) {
                while (!operadores.isEmpty() && precedencia(operadores.peek()) >= precedencia(token)) {
                    saida.add(operadores.pop());
                }
                operadores.push(token);
            } else if (token.equals("(")) {
                operadores.push(token);
            } else if (token.equals(")")) {
                while (!operadores.peek().equals("(")) {
                    saida.add(operadores.pop());
                }
                operadores.pop();
            }
        }

        while (!operadores.isEmpty()) {
            saida.add(operadores.pop());
        }

        return saida.toArray(new String[0]);
    }

    private static int precedencia(String op) {
        switch (op) {
            case "+": case "-": return 1;
            case "*": case "/": return 2;
            default: return 0;
        }
    }
}

