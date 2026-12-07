package org.academy.controller;

import lombok.AllArgsConstructor;
import org.academy.entity.Person;
import org.academy.service.PersonService;

import java.util.Scanner;

@AllArgsConstructor
public class PersonController {

    private final Scanner scanner = new Scanner(System.in);
    private static final String REGISTRATION = "Меню регистрации";

    private final PersonService personService;

    public void create() {
        System.out.println(REGISTRATION);
        System.out.print("Введите логин: ");
        String username = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();
        System.out.print("Введите почту: ");
        String email = scanner.nextLine();
        Person person = new Person(username, password, email);
        //validatePerson();
        personService.create(person);
    }
}
