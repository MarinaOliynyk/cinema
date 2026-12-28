package org.academy.repository.impl;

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

public class FilmRepositoryImpl implements FilmRepository {

    private static final String CREATE_FILM_SQL = "INSERT INTO films (title, date_time) VALUES (?, ?)";
    private static final String GET_ALL_FILMS_SQL = "SELECT * FROM films;";
    private static final String GET_BY_FILM_ID_SQL = "SELECT * FROM films WHERE id = ?";


    @Override
    public boolean create(Film film) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_FILM_SQL);
            statement.setString(1, film.getTitle());
            statement.setObject(2, film.getDateTime());
            if (statement.executeUpdate() > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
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
                return new Film(filmId, title, dateTime);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Film> getAll() {
        try (Connection connection = ConnectionManager.open()) {
            List<Film> films = new ArrayList<>();
            PreparedStatement statement = connection.prepareStatement(GET_ALL_FILMS_SQL);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                Integer id = result.getInt("id");
                String title = result.getString("title");
                LocalDateTime dateTime = result.getObject("date_time", LocalDateTime.class);
                Film film = new Film(id, title, dateTime);
                films.add(film);
            }
            return films;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Film update(Film entity) {
        return null;
    }

    @Override
    public Film delete(Integer integer) {
        return null;
    }
}
