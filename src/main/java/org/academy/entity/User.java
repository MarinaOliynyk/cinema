package org.academy.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.academy.entity.enums.Role;

@Data
@AllArgsConstructor
public class User {

    private Integer id;
    private String login;
    private String password;
    private Role role;

    public User(String login, String password, Role role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }
}
