package org.academy;

import lombok.extern.slf4j.Slf4j;
import org.academy.controller.FilmController;
import org.academy.controller.TicketController;
import org.academy.controller.UserController;
import org.academy.controller.UserMenuController;
import org.academy.controller.WelcomeController;
import org.academy.repository.FilmRepository;
import org.academy.repository.TicketRepository;
import org.academy.repository.UserRepository;
import org.academy.repository.impl.FilmRepositoryImpl;
import org.academy.repository.impl.TicketRepositoryImpl;
import org.academy.repository.impl.UserRepositoryImpl;
import org.academy.service.FilmService;
import org.academy.service.TicketService;
import org.academy.service.UserService;
import org.academy.service.impl.FilmServiceImpl;
import org.academy.service.impl.TicketServiceImpl;
import org.academy.service.impl.UserServiceImpl;

@Slf4j
public class Application {

    public void run() {
        log.info("Приложение запущено");
        UserRepository userRepository = new UserRepositoryImpl();
        FilmRepository filmRepository = new FilmRepositoryImpl();
        TicketRepository ticketRepository = new TicketRepositoryImpl(userRepository, filmRepository);

        UserService userService = new UserServiceImpl(userRepository);
        FilmService filmService = new FilmServiceImpl(filmRepository);
        TicketService ticketService = new TicketServiceImpl(ticketRepository);

        UserController userController = new UserController(userService);
        FilmController filmController = new FilmController(filmService);
        TicketController ticketController = new TicketController(ticketService, ticketRepository, filmRepository);
        UserMenuController userMenuController = new UserMenuController(filmController, ticketController);
        WelcomeController welcomeController = new WelcomeController(userController, userMenuController);
        welcomeController.start();
    }
}
