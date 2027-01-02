package org.academy.repository.impl;

import lombok.extern.slf4j.Slf4j;
import org.academy.entity.Film;
import org.academy.repository.FilmRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class FilmRepositoryImpl implements FilmRepository {

    private static final String CREATE_FILM_SQL = "INSERT INTO films (title, date_time, price) VALUES (?, ?, ?)";
    private static final String GET_ALL_FILMS_SQL = "SELECT * FROM films;";
    private static final String GET_BY_FILM_ID_SQL = "SELECT * FROM films WHERE id = ?";
    private static final String UPDATE_FILM_SQL = "UPDATE films SET title = ?, date_time = ?, price = ? WHERE id = ?";
    private static final String DELETE_FILM_SQL = "DELETE FROM films WHERE id = ?";


    @Override
    public boolean create(Film film) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_FILM_SQL);
            statement.setString(1, film.getTitle());
            statement.setObject(2, film.getDateTime());
            statement.setDouble(3, film.getPrice());
            log.debug("SQL: {}", CREATE_FILM_SQL);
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
    public Film getById(Integer id) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_BY_FILM_ID_SQL);
            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                Integer filmId = result.getInt("id");
                String title = result.getString("title");
                LocalDateTime dateTime = result.getObject("date_time", LocalDateTime.class);
                double price = result.getDouble("price");
                return new Film(filmId, title, dateTime, price);
            }
        } catch (SQLException e) {
            log.error("Error in getById: {}", e.getMessage());
        }
        return null;
    }

    @Override
    public List<Film> getAll() {
        List<Film> films = new ArrayList<>();
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_ALL_FILMS_SQL);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                Integer id = result.getInt("id");
                String title = result.getString("title");
                LocalDateTime dateTime = result.getObject("date_time", LocalDateTime.class);
                double price = result.getDouble("price");
                Film film = new Film(id, title, dateTime, price);
                films.add(film);
            }
        } catch (SQLException e) {
            log.error("Error in getAll: {}", e.getMessage());
        }
        return films;
    }

    @Override
    public Film update(Film film) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(UPDATE_FILM_SQL);
            statement.setString(1, film.getTitle());
            statement.setObject(2, film.getDateTime());
            statement.setDouble(3, film.getPrice());
            statement.setInt(4, film.getId());
            if (statement.executeUpdate() > 0) {
                return film;
            }
        } catch (SQLException e) {
            log.error("Error in update: {}", e.getMessage());
        }
        return null;
    }

    @Override
    public Film delete(Integer id) {
        Film film = getById(id);
        if (film == null) return null;

        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(DELETE_FILM_SQL);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            log.error("Error in delete: {}", e.getMessage());
        }
        return film;
    }
}
