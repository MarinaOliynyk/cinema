package org.academy.repository;

import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;

import java.util.List;

public interface TicketRepository extends CrudRepository<Ticket, Integer> {
    List<Ticket> findByUser(User user);
    List<Ticket> findByFilm(Film film);

}
