package org.academy.controller;

import lombok.RequiredArgsConstructor;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;
import org.academy.repository.FilmRepository;
import org.academy.repository.TicketRepository;
import org.academy.service.TicketService;
import org.academy.util.UserLogger;

import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final TicketRepository ticketRepository;
    private final FilmRepository filmRepository;
    private final Scanner scanner = new Scanner(System.in);

    private static final String BUY_TICKET = "Меню по покупке билета";

    public void buyTicket(User user) {
        System.out.println(BUY_TICKET);
        List<Film> allFilms = filmRepository.getAll();
        for (Film film : allFilms) {
            System.out.println(film);
        }
        System.out.print("Выберите фильм по id: ");
        int id = readInt();
        Film film = filmRepository.getById(id);
        if (film == null) {
            System.out.println("Фильм не найден.");
            return;
        }
        System.out.print("Введите номер места: ");
        int seat = readInt();
        double price = film.getPrice();
        ticketService.buyTicket(user, film, seat, price);
        UserLogger.log(user.getLogin(), "Пользователь купил билет на фильм \"" + film.getTitle() + "\".");
    }

    public void returnTicket() {
        System.out.print("Введите id билета для возврата: ");
        int id = readInt();
        Ticket ticket = ticketRepository.getById(id);
        if (ticket == null) {
            System.out.println("Билет с таким id не найден.");
            return;
        }
        ticketService.returnTicket(ticket);
        UserLogger.log(ticket.getUser().getLogin(), "Пользователь вернул билет.");
        System.out.println("Билет возвращён.");
    }

    public List<Ticket> showUserTickets(User user) {
        List<Ticket> tickets = ticketService.getUserTickets(user);
        return tickets;
    }

    private int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка ввода. Введите число: ");
            }
        }
    }
}
