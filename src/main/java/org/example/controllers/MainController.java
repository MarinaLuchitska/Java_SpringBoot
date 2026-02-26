package org.example.controllers;

import org.example.dao.CarDao;
import org.example.models.Car;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//реалізувати запити
//get /cars
//get /cars/{id}
//post /cars
//delete /cars/{id}
//get cars/power/{value} (знайти всі по потужності)
//get cars/producer/{value} (знайти всі по виробнику)
//Дані про автівки зберігаються в масиві. БД не використовується.
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cars")
public class MainController {

     private CarDao carDao;

     public MainController(CarDao carDao) {
          this.carDao = carDao;
     }

     //get /cars
//     http://localhost:8080/cars
     @GetMapping
     public ResponseEntity<List<Car>> getAll(){
          List<Car> all = carDao.findAll();
          return new ResponseEntity<>(all, HttpStatus.OK);
     }
     //get /cars/{id}
//     http://localhost:8080/cars/3
     @GetMapping("/{id}")
     public ResponseEntity<Car> getById(@PathVariable int id) {
          Optional<Car> carById = carDao.findById(id);
          return new ResponseEntity<>(carById.get(),HttpStatus.OK);
     }
     //post /cars
//     http://localhost:8080/cars/
     @PostMapping("/")
     public void postCars(@RequestBody Car car){
          carDao.save(car);
     }
     //delete /cars/{id}
//     http://localhost:8080/cars/2
     @DeleteMapping("/{id}")
     public ResponseEntity<List<Car>> deleteCar(@PathVariable int id){
          carDao.deleteById(id);
          return new ResponseEntity<>(carDao.findAll(),HttpStatus.ACCEPTED);
     }
//     http://localhost:8080/cars/power/190
     //get cars/power/{value}
     @GetMapping("/power/{value}")
     public List<Car> getByPower(@PathVariable int value){
          return carDao.findByPower(value);
     }
     //get cars/producer/{value} (знайти всі по виробнику)
//     http://localhost:8080/cars/producer/audi
     @GetMapping("/producer/{value}")
     List<Car> getByProducer(@PathVariable String value) {
          return carDao.findByProducer(value);
     }


}
