package org.academy.service.impl;

import lombok.RequiredArgsConstructor;
import org.academy.entity.User;
import org.academy.repository.UserRepository;
import org.academy.service.UserService;
import org.academy.validation.UserValidator;

import java.util.Base64;
import java.util.Optional;

@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void register(User user) {
        UserValidator.validate(user);
        Optional<User> existingUser = userRepository.findByLogin(user.getLogin());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Пользователь с таким логином уже существует");
        }
        String hashedPassword = Base64.getEncoder().encodeToString(user.getPassword().getBytes());
        user.setPassword(hashedPassword);
        boolean isCreated = userRepository.create(user);
        if (!isCreated) {
            throw new RuntimeException("Пользователь не был создан");
        }
    }

    @Override
    public Optional<User> login(String login, String password) {
        Optional<User> existingUser = userRepository.findByLogin(login);
        if (existingUser.isEmpty()) {
            return Optional.empty();
        }
        String hashedPassword = Base64.getEncoder().encodeToString(password.getBytes());
        if (hashedPassword.equals(existingUser.get().getPassword())) {
            return Optional.of(existingUser.get());
        }
        return Optional.empty();
    }
}
