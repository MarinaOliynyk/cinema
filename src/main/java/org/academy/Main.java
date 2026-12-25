package org.academy;

import org.academy.entity.User;
import org.academy.repository.impl.UserRepositoryImpl;

import java.util.Optional;

import static org.academy.entity.enums.Role.USER;


public class Main {

    public static void main(String[] args) {
/**перенести всё из Main оставив только запуск
 * Application app = new Application();
 * app.run();
 */
        UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
        User user = new User("Sasha", "1234", USER);
        userRepositoryImpl.create(user);
        Optional<User> byLogin = userRepositoryImpl.findByLogin(user.getLogin());
        System.out.println(byLogin);
    }
}