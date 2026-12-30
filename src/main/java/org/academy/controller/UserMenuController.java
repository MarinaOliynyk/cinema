package org.academy.controller;

import lombok.RequiredArgsConstructor;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;

import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class UserMenuController {

    private final FilmController filmController;
    private final TicketController ticketController;
    private final Scanner scanner = new Scanner(System.in);

    private static final String STEP_1 = "1";
    private static final String STEP_2 = "2";
    private static final String STEP_3 = "3";
    private static final String STEP_4 = "4";
    private static final String STEP_0 = "0";
    private static final String WELCOME = """
             Меню пользователя
             1. просмотреть фильмы
             2. купить билет
             3. вернуть билет
             4. посмотреть купленные билеты
             0. выйти
             Ввод:\s
            \s""";

    public void start(User user) {
        while (true) {
            System.out.print(WELCOME);
            String step = scanner.nextLine();
            if (STEP_1.equals(step)) {
                List<Film> films = filmController.showAllFilms();
                if (films.isEmpty()) {
                    System.out.println("Сейчас нет доступных сеансов. Попробуйте позже");
                } else {
                    for (Film film : films) {
                        System.out.println(film);
                    }
                }
            } else if (STEP_2.equals(step)) {
                ticketController.buyTicket(user);
            } else if (STEP_3.equals(step)) {
                ticketController.returnTicket();
            } else if (STEP_4.equals(step)) {
                List<Ticket> tickets = ticketController.showUserTickets(user);
                if (tickets.isEmpty()) {
                    System.out.println("У вас нет купленных билетов.");
                } else {
                    for (Ticket ticket : tickets) {
                        System.out.println(ticket);
                    }
                }
            } else if (STEP_0.equals(step)) {
                System.out.println("Ждем Вас снова");
                break;
            } else {
                System.out.println("Неверный ввод. Попробуйте ещё раз.");
            }
        }
    }
}
