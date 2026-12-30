package org.academy.service;

import org.academy.entity.User;

import java.util.Optional;

public interface UserService {

    void register(User user);

    Optional<User> login(String login, String password);

}
