package org.academy.repository.impl;

import lombok.extern.slf4j.Slf4j;
import org.academy.entity.User;
import org.academy.entity.enums.Role;
import org.academy.repository.UserRepository;
import org.academy.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
public class UserRepositoryImpl implements UserRepository {

    private static final String CREATE_USER_SQL = "INSERT INTO users (login, password, role) VALUES (?, ?, ?)";
    private static final String GET_USER_BY_LOGIN_SQL = "SELECT * FROM users WHERE login = ?";
    private static final String GET_USER_BY_ID_SQL = "SELECT * FROM users WHERE id = ?";
    private static final String GET_ALL_USERS_SQL = "SELECT * FROM users";
    private static final String UPDATE_USER_SQL = "UPDATE users SET login = ?, password = ?, role = ? WHERE id = ?";
    private static final String DELETE_USER_SQL = "DELETE FROM users WHERE id = ?";

    @Override
    public Optional<User> findByLogin(String login) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_USER_BY_LOGIN_SQL);
            statement.setString(1, login);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                int id = result.getInt("id");
                String userLogin = result.getString("login");
                String password = result.getString("password");
                Role role = Role.valueOf(result.getString("role"));
                User user = new User(id, userLogin, password, role);
                return Optional.of(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    @Override
    public boolean create(User user) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(CREATE_USER_SQL);
            statement.setString(1, user.getLogin());
            statement.setString(2, user.getPassword());
            statement.setString(3, String.valueOf(user.getRole()));
            log.debug("SQL: {}", CREATE_USER_SQL);
            if (statement.executeUpdate() != 0) {
                return true;
            }
        } catch (SQLException e) {
            log.error("Error creating user: {}", e.getMessage());
            return false;
        }
        return false;
    }

    @Override
    public User getById(Integer id) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(GET_USER_BY_ID_SQL);
            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                int userId = result.getInt("id");
                String login = result.getString("login");
                String password = result.getString("password");
                Role role = Role.valueOf(result.getString("role"));
                return new User(userId, login, password, role);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<User> getAll() {
        try (Connection connection = ConnectionManager.open()) {
            List<User> users = new ArrayList<>();
            PreparedStatement statement = connection.prepareStatement(GET_ALL_USERS_SQL);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                String login = result.getString("login");
                String password = result.getString("password");
                Role role = Role.valueOf(result.getString("role"));
                users.add(new User(id, login, password, role));
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User update(User user) {
        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(UPDATE_USER_SQL);
            statement.setString(1, user.getLogin());
            statement.setString(2, user.getPassword());
            statement.setString(3, user.getRole().name());
            statement.setInt(4, user.getId());
            if (statement.executeUpdate() > 0) {
                return user;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public User delete(Integer id) {
        User user = getById(id);
        if (user == null) return null;

        try (Connection connection = ConnectionManager.open()) {
            PreparedStatement statement = connection.prepareStatement(DELETE_USER_SQL);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return user;
    }
}
