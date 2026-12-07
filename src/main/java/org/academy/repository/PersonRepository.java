package org.academy.repository;

import org.academy.entity.Person;

public interface PersonRepository extends CrudRepository<Person, Integer>{

    Person getByUsername(String username);

    Person deleteByUsername(String username); //username должен быть уникальным

}
