package org.academy.controller;

import lombok.RequiredArgsConstructor;
import org.academy.entity.User;
import org.academy.entity.enums.Role;
import org.academy.exception.AuthenticationException;
import org.academy.service.UserService;
import org.academy.util.UserLogger;

import java.util.Optional;
import java.util.Scanner;

@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final Scanner scanner = new Scanner(System.in);

    private static final String REGISTRATION = "Меню регистрации";

    public void create() {
        System.out.println(REGISTRATION);
        System.out.print("Введите логин: ");
        String login = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();
        User user = new User(login, password, Role.USER);
        userService.register(user);
        UserLogger.log(login, "Пользователь " + login + " зарегистрировался.");
        System.out.println("Пользователь " + login + " зарегистрирован.");
    }

    public User login() {
        System.out.print("Введите логин: ");
        String login = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();
        Optional<User> user = userService.login(login, password);
        User loggedInUser = user.orElseThrow(() -> new AuthenticationException("Неверный логин или пароль"));
        System.out.println("Вы вошли как " + loggedInUser.getLogin());
        UserLogger.log(login, "Пользователь " + login + " вошел в приложение.");
        return loggedInUser;
    }

}
