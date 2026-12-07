package org.academy.service.impl;

import lombok.AllArgsConstructor;
import org.academy.entity.Person;
import org.academy.repository.impl.PersonRepositoryImpl;
import org.academy.service.PersonService;
import org.academy.validation.PersonValidation;

import java.util.List;

@AllArgsConstructor
public class PersonServiceImpl implements PersonService {

    private PersonRepositoryImpl personRepository;

    @Override
    public void create(Person person) {
        PersonValidation.validate(person); //step1
        boolean isCreated = personRepository.create(person); //step2

        if (!isCreated) {
            throw new RuntimeException("Пользователь с id: " + person.getId() + " не был создан.");
        }

        System.out.println("Пользователь " + person.getUsername() + " зарегистрирован!");

        showAllUsers();
    }

    private void showAllUsers() {
        List<Person> people = personRepository.getAll();
        for (Person person : people) {
            System.out.println(person);
        }
    }

}
