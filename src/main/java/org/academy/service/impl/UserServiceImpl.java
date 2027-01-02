package org.academy.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.academy.entity.User;
import org.academy.repository.UserRepository;
import org.academy.service.UserService;
import org.academy.validation.UserValidator;

import java.util.Base64;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void register(User user) {
        UserValidator.validate(user);
        Optional<User> existingUser = userRepository.findByLogin(user.getLogin());
        if (existingUser.isPresent()) {
            log.error("User with this [username: {}] already exists", user.getLogin());
            throw new RuntimeException("Пользователь с таким логином уже существует");
        }
        String hashedPassword = Base64.getEncoder().encodeToString(user.getPassword().getBytes());
        user.setPassword(hashedPassword);
        boolean isCreated = userRepository.create(user);
        if (!isCreated) {
            log.error("User wasn't created");
            throw new RuntimeException("Пользователь не был создан");
        }
        log.info("User {} registered", user.getLogin());
    }

    @Override
    public Optional<User> login(String login, String password) {
        Optional<User> existingUser = userRepository.findByLogin(login);
        if (existingUser.isEmpty()) {
            log.error("Login failed: user {} not found", login);
            return Optional.empty();
        }
        String hashedPassword = Base64.getEncoder().encodeToString(password.getBytes());
        if (hashedPassword.equals(existingUser.get().getPassword())) {
            log.info("User {} logged in", login);
            return Optional.of(existingUser.get());
        }
        log.error("Login failed: wrong password for user {}", login);
        return Optional.empty();
    }
}
