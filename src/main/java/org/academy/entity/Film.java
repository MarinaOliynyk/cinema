package org.academy.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Film {

    private Integer id;
    private String title;
    private LocalDateTime dateTime;
    private Double price;
    private List<Ticket> tickets;

    public Film(Integer id, String title, LocalDateTime dateTime, Double price) {
        this.id = id;
        this.title = title;
        this.dateTime = dateTime;
        this.price = price;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return "Фильм №" + id + ": \"" + title + "\" | " + dateTime.format(formatter) + " | Цена: " + price;
    }
}
