package org.example.controllers;

import org.example.model.Car;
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

@RestController
@RequestMapping("/cars")
public class MainController {
     ArrayList<Car> carArrayList = new ArrayList<>();
     public MainController(){
          carArrayList.add(new Car(1, "A4", "Audi", 190));
          carArrayList.add( new Car(2, "C-Class", "Mercedes", 204));
          carArrayList.add( new Car(3, "Mustang", "Ford", 450));
          carArrayList.add( new Car(4, "Corolla", "Toyota", 132));
          carArrayList.add( new Car(5, "Model 3", "Tesla", 283));
     }
     //get /cars
//     http://localhost:8080/cars
     @GetMapping
     public ResponseEntity<List<Car>> getAll(){
          return new ResponseEntity<>(this.carArrayList, HttpStatus.OK);
     }
     //get /cars/{id}
//     http://localhost:8080/cars/3
     @GetMapping("/{id}")
     public ResponseEntity<Car> getById(@PathVariable int id) {
          return carArrayList.stream()
                  .filter(car -> car.getId() == id)
                  .findFirst()
                  .map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
     }
     //post /cars
//     http://localhost:8080/cars/
     @PostMapping("/")
     public void postCars(@RequestBody Car car){
          carArrayList.add(car);
          System.out.println(carArrayList);
     }
     //delete /cars/{id}
//     http://localhost:8080/cars/2
     @DeleteMapping("/{id}")
     public ResponseEntity<List<Car>> deleteCar(@PathVariable int id){
          carArrayList.removeIf(car -> car.getId() == id);
          return new ResponseEntity<>(carArrayList,HttpStatus.ACCEPTED);
     }
//     http://localhost:8080/cars/power/190
     //get cars/power/{value}
     @GetMapping("/power/{value}")
     public ResponseEntity<List<Car>> getByPower(@PathVariable int value){
          List<Car> resultPower =carArrayList.stream()
                  .filter(car -> car.getPower()== value)
                  .toList();
          return new ResponseEntity<>(resultPower,HttpStatus.OK);
     }
     //get cars/producer/{value} (знайти всі по виробнику)
//     http://localhost:8080/cars/producer/audi
     @GetMapping("/producer/{value}")
     public ResponseEntity<List<Car>> getByProducer(@PathVariable String value){
          List<Car> resultValue = carArrayList.stream()
                  .filter(car -> car.getProducer().equalsIgnoreCase(value))
                  .toList();
          return new ResponseEntity<>(resultValue,HttpStatus.OK);

     }


}
