package org.academy.controller;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class WelcomeController {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String STEP_1 = "1";
    private static final String STEP_2 = "2";
    private static final String STEP_0 = "0";
    private static final String WELCOME = """
            Добро пожаловать в Голубая волна
            1. вход
            2. регистрация
            0. выход
            Ввод:\s
           \s""";

    private final PersonController personController;

    public void start() {
        System.out.print(WELCOME);
        String step = scanner.nextLine();
        if (STEP_1.equals(step)) {
            //меню входа
        }
        if (STEP_2.equals(step)) {
            personController.create();
        }
        if (STEP_0.equals(step)) {
            //выйти из программы
        }
    }
}