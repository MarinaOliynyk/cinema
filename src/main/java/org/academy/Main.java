package org.academy;

import org.academy.controller.PersonController;
import org.academy.controller.WelcomeController;
import org.academy.entity.Person;
import org.academy.repository.impl.PersonRepositoryImpl;
import org.academy.service.PersonService;
import org.academy.service.impl.PersonServiceImpl;

public class Main {

    public static void main(String[] args) {
        PersonRepositoryImpl personRepositoryImpl = new PersonRepositoryImpl();
        PersonService personService = new PersonServiceImpl(personRepositoryImpl);
        PersonController personController = new PersonController(personService);
        WelcomeController welcomeController = new WelcomeController(personController);
        welcomeController.start();

        PersonRepositoryImpl personRepository = new PersonRepositoryImpl();
        Person person = personRepository.getById(4);
        System.out.println(person);
    }
}