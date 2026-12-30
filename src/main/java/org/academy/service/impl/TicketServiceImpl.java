package org.academy.service.impl;

import lombok.RequiredArgsConstructor;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;
import org.academy.repository.TicketRepository;
import org.academy.service.TicketService;

import java.util.List;

@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;


    @Override
    public void buyTicket(User user, Film film, int seat, double price) {
        Ticket ticket = new Ticket(null, user, film, seat, price, true);
        boolean isCreated = ticketRepository.create(ticket);
        if (!isCreated) {
            throw new RuntimeException("Билет не был создан");
        }
    }

    @Override
    public void returnTicket(Ticket ticket) {
        ticket.setIsSeatSold(false);
        ticket.setUser(null);
        ticketRepository.update(ticket);
    }

    @Override
    public List<Ticket> getUserTickets(User user) {
        return ticketRepository.findByUser(user);
    }
}
