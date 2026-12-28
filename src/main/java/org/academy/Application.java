package org.academy;

import org.academy.repository.FilmRepository;
import org.academy.repository.TicketRepository;
import org.academy.repository.UserRepository;
import org.academy.repository.impl.FilmRepositoryImpl;
import org.academy.repository.impl.TicketRepositoryImpl;
import org.academy.repository.impl.UserRepositoryImpl;

public class Application {

    public void run() {
        UserRepository userRepository = new UserRepositoryImpl();
        FilmRepository filmRepository = new FilmRepositoryImpl();
        TicketRepository ticketRepository = new TicketRepositoryImpl(userRepository, filmRepository);
        /**
         * Добавить сервисы, контроллеры
         * реализация запуска меню
         */
    }
}
