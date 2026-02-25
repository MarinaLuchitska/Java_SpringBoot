package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
//Створити модель
//Car
//id
//model
//producer
//power

@AllArgsConstructor
@Data
@Getter
@Setter
public class Car {
    private int id;
    private String model;
    private  String producer;
    private int power;


}
