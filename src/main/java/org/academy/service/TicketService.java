package org.academy.service;

import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;

import java.util.List;

public interface TicketService {

    void buyTicket(User user, Film film, int seat, double price);

    void returnTicket(Ticket ticket);

    List<Ticket> getUserTickets(User user);
}
