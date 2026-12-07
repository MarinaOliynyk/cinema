package org.academy.validation;

import org.academy.entity.Person;
import org.academy.exception.EmailException;

public final class PersonValidation {

    public static void validate(Person person) {
//email
        boolean isEmailInvalid = person.getEmail().length() > 50;
        if (isEmailInvalid) {
            throw new EmailException("Почта пользователя не валидна: " + person.getEmail());
        }
    }

}
