package org.academy.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;
import org.academy.repository.TicketRepository;
import org.academy.service.TicketService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;


    @Override
    public void buyTicket(User user, Film film, int seat, double price) {
        Ticket ticket = new Ticket(null, user, film, seat, price, true);
        boolean isCreated = ticketRepository.create(ticket);
        if (!isCreated) {
            log.error("Ticket wasn't created for user {} and film {}", user.getLogin(), film.getTitle());
            throw new RuntimeException("Билет не был создан");
        }
        log.info("User {} bought a ticket for film {} (seat {})", user.getLogin(), film.getTitle(), seat);
    }

    @Override
    public void returnTicket(Ticket ticket) {
        if (ticket.getUser() == null) {
            log.warn("Attempt to return a non-existent ticket");
            return;
        }

        String login = ticket.getUser().getLogin();
        ticket.setIsSeatSold(false);
        ticket.setUser(null);
        ticketRepository.update(ticket);
        log.info("User {} returned a ticket for film {}", login, ticket.getFilm().getTitle());
    }

    @Override
    public List<Ticket> getUserTickets(User user) {
        return ticketRepository.findByUser(user);
    }
}
