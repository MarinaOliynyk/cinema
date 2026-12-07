package org.academy.service;

import org.academy.entity.Person;

public interface PersonService {
    /**
     * Метод регистрации пользователя
     * @param person
     */
    void create(Person person);

}
