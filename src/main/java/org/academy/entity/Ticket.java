package org.academy.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {

    private Integer id;
    private User user;
    private Film film;
    private Integer seat;
    private Double price;
    private Boolean isSeatSold;
}
