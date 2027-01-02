package org.academy.service.impl;

import lombok.AllArgsConstructor;
import org.academy.entity.Film;
import org.academy.repository.FilmRepository;
import org.academy.service.FilmService;

import java.util.List;

@AllArgsConstructor
public class FilmServiceImpl implements FilmService {

    private final FilmRepository filmRepository;

    @Override
    public void create(Film film) {
        boolean isCreated = filmRepository.create(film);

        if (!isCreated) {
            throw new RuntimeException("Фильм с id: " + film.getId() + " не был создан.");
        }
        System.out.println("Фильм " + film.getTitle() + "  в БД!");
    }

    @Override
    public List<Film> getAllFilms() {
        return filmRepository.getAll();
    }
}
