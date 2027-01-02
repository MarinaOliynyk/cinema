package org.academy.service;

import org.academy.entity.Film;

import java.util.List;

public interface FilmService {

    void create(Film film);

    List<Film> getAllFilms();
}
