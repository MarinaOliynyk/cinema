package org.academy.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.academy.entity.User;
import org.academy.exception.AuthenticationException;

import java.util.Scanner;

@Slf4j
@AllArgsConstructor
public class WelcomeController {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String STEP_1 = "1";
    private static final String STEP_2 = "2";
    private static final String STEP_0 = "0";
    private static final String WELCOME = """
             Добро пожаловать в Max3D
             1. войти
             2. регистрация
             0. закрыть
             Ввод:\s
            \s""";

    private final UserController userController;
    private final UserMenuController userMenuController;

    public void start() {
        while (true) {
            System.out.print(WELCOME);
            String step = scanner.nextLine();
            log.debug("User selected menu point {}", step);
            // TODO: доработать UX — при неверном пароле возвращать в меню входа, а не в главное меню
            if (STEP_1.equals(step)) {
                try {
                    User user = userController.login();
                    userMenuController.start(user);
                } catch (AuthenticationException e) {
                    System.out.println(e.getMessage());
                }
            } else if (STEP_2.equals(step)) {
                userController.create();
            } else if (STEP_0.equals(step)) {
                System.out.println("Ждем Вас снова");
                break;
            } else {
                System.out.println("Неверный ввод. Попробуйте ещё раз.");
            }
        }
    }
}