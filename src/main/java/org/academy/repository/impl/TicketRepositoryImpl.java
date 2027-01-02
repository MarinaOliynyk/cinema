package org.academy.repository.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.academy.entity.Film;
import org.academy.entity.Ticket;
import org.academy.entity.User;
import org.academy.repository.FilmRepository;
import org.academy.repository.TicketRepository;
import org.academy.repository.UserRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class TicketRepositoryImpl implements TicketRepository {

    private static final String CREATE_TICKET_SQL = "INSERT INTO tickets (user_id, film_id, seat, price, is_seat_sold)" +
            " VALUES (?, ?, ?, ?, ?)";
    private static final String GET_TICKETS_BY_FILM_SQL = "SELECT * FROM tickets WHERE film_id = ?";
    private static final String GET_TICKETS_BY_USER_SQL = "SELECT * FROM tickets WHERE user_id = ?";
    private static final String GET_TICKET_BY_ID_SQL = "SELECT * FROM tickets WHERE id = ?";
    private static final String GET_ALL_TICKETS_SQL = "SELECT * FROM tickets";
    private static final String UPDATE_TICKET_SQL = "UPDATE tickets SET user_id = ?, seat = ?, price = ?, is_seat_sold = ? WHERE id = ?";
    private static final String DELETE_TICKET_SQL = "DELETE FROM tickets WHERE id = ?";

    private final UserRepository userRepository;
    private final FilmRepository filmRepository;

    @Override
    public List<Ticket> findByUser(User user) {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_TICKETS_BY_USER_SQL);
            statement.setInt(1, user.getId());
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                Integer filmId = result.getObject("film_id", Integer.class);
                Film film = filmId != null ? filmRepository.getById(filmId) : null;
                int seat = result.getInt("seat");
                double price = result.getDouble("price");
                boolean isSeatSold = result.getBoolean("is_seat_sold");
                Ticket ticket = new Ticket(id, user, film, seat, price, isSeatSold);
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            log.error("Error in findByUser: {}", e.getMessage());
        }
        return tickets;
    }

    @Override
    public List<Ticket> findByFilm(Film film) {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_TICKETS_BY_FILM_SQL);
            statement.setInt(1, film.getId());
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                Integer userId = result.getObject("user_id", Integer.class);
                Integer filmId = result.getObject("film_id", Integer.class);
                User user = userId != null ? userRepository.getById(userId) : null;
                Film ticketFilm = filmId != null ? filmRepository.getById(filmId) : null;
                int seat = result.getInt("seat");
                double price = result.getDouble("price");
                boolean isSeatSold = result.getBoolean("is_seat_sold");
                Ticket ticket = new Ticket(id, user, ticketFilm, seat, price, isSeatSold);
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            log.error("Error in findByFilm: {}", e.getMessage());
        }
        return tickets;
    }

    @Override
    public boolean create(Ticket ticket) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_TICKET_SQL);
            if (ticket.getUser() != null) {
                statement.setInt(1, ticket.getUser().getId());
            } else {
                statement.setNull(1, Types.INTEGER);
            }
            statement.setInt(2, ticket.getFilm().getId());
            statement.setInt(3, ticket.getSeat());
            statement.setDouble(4, ticket.getPrice());
            statement.setBoolean(5, ticket.getIsSeatSold());
            log.debug("SQL: {}", CREATE_TICKET_SQL);
            if (statement.executeUpdate() > 0) {
                return true;
            }
        } catch (SQLException e) {
            log.error("Error in create: {}", e.getMessage());
            return false;
        }
        return false;
    }

    @Override
    public Ticket getById(Integer id) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_TICKET_BY_ID_SQL);
            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                int ticketId = result.getInt("id");
                Integer userId = result.getObject("user_id", Integer.class);
                Integer filmId = result.getObject("film_id", Integer.class);
                User user = userId != null ? userRepository.getById(userId) : null;
                Film film = filmId != null ? filmRepository.getById(filmId) : null;
                int seat = result.getInt("seat");
                double price = result.getDouble("price");
                boolean isSeatSold = result.getBoolean("is_seat_sold");
                return new Ticket(ticketId, user, film, seat, price, isSeatSold);
            }
        } catch (SQLException e) {
            log.error("Error in getById: {}", e.getMessage());
        }
        return null;
    }

    @Override
    public List<Ticket> getAll() {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_ALL_TICKETS_SQL);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                Integer userId = result.getObject("user_id", Integer.class);
                Integer filmId = result.getObject("film_id", Integer.class);
                User user = userId != null ? userRepository.getById(userId) : null;
                Film film = filmId != null ? filmRepository.getById(filmId) : null;
                int seat = result.getInt("seat");
                double price = result.getDouble("price");
                boolean isSeatSold = result.getBoolean("is_seat_sold");
                Ticket ticket = new Ticket(id, user, film, seat, price, isSeatSold);
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            log.error("Error in getAll: {}", e.getMessage());
        }
        return tickets;
    }

    @Override
    public Ticket update(Ticket ticket) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(UPDATE_TICKET_SQL);
            if (ticket.getUser() != null) {
                statement.setInt(1, ticket.getUser().getId());
            } else {
                statement.setNull(1, Types.INTEGER);
            }
            statement.setInt(2, ticket.getSeat());
            statement.setDouble(3, ticket.getPrice());
            statement.setBoolean(4, ticket.getIsSeatSold());
            statement.setInt(5, ticket.getId());
            if (statement.executeUpdate() > 0) {
                return ticket;
            }
        } catch (SQLException e) {
            log.error("Error in update: {}", e.getMessage());
        }
        return null;
    }

    @Override
    public Ticket delete(Integer id) {
        Ticket ticket = getById(id);
        if (ticket == null) return null;

        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(DELETE_TICKET_SQL);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            log.error("Error in delete: {}", e.getMessage());
        }
        return ticket;
    }
}
