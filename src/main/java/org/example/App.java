package org.example;
//Створити модель
//Car
//id
//model
//producer
//power

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//реалізувати запити
//get /cars
//get /cars/{id}
//post /cars
//delete /cars/{id}
//get cars/power/{value} (знайти всі по потужності)
//get cars/producer/{value} (знайти всі по виробнику)
//Дані про автівки зберігаються в масиві. БД не використовується.

@SpringBootApplication
public class SpringbootDemosApplication {
    public static void main( String[] args )
    {
        SpringApplication.run(SpringbootDemosApplication.class, args);
    }
}
