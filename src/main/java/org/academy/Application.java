package org.academy;

import org.academy.repository.UserRepository;
import org.academy.repository.impl.UserRepositoryImpl;

public class Application {

    public void run() {
        UserRepository userRepository = new UserRepositoryImpl();
        /**
         * не забыть добавить сервисы, контроллеры
         * реализация запуска меню
         */
    }
}
