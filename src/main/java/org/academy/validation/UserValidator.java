package org.academy.validation;


import org.academy.entity.User;
import org.academy.exception.ValidationException;

public final class UserValidator {

    public static void validate(User user) {
        if (user.getLogin() == null || user.getLogin().isEmpty()) {
            throw new ValidationException("Логин не может быть пустым");
        }
        if (user.getPassword() == null || user.getPassword().length() < 4) {
            throw new ValidationException("Пароль слишком короткий");
        }
    }
}
