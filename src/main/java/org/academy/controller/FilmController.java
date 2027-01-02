package org.academy.controller;

import lombok.RequiredArgsConstructor;
import org.academy.entity.Film;
import org.academy.service.FilmService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class FilmController {

    private final FilmService filmService;
    private final Scanner scanner = new Scanner(System.in);

    private static final String CREATE_FILM = "Меню добавления фильма";

    public List<Film> showAllFilms() {
        return filmService.getAllFilms();
    }

    public void createFilm() {
        System.out.println(CREATE_FILM);
        System.out.print("Введите название фильма: ");
        String title = scanner.nextLine();
        System.out.print("Введите дату и время (в формате, dd.MM.yyyy HH:mm): ");
        String dateTime = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        try {
            LocalDateTime localDateTime = LocalDateTime.parse(dateTime, formatter);
            System.out.print("Введите цену билета: ");
            double price = scanner.nextDouble();
            scanner.nextLine();
            Film film = new Film(null, title, localDateTime, price);
            filmService.create(film);
        } catch (DateTimeParseException e) {
            System.out.println("Ошибка: неверный формат даты. Попробуйте снова.");
        }
    }
}
