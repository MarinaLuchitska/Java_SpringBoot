package org.example.controlers;

import org.example.model.Car;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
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
     @GetMapping("/")
     public ResponseEntity<String> homeGet(){
          return  new ResponseEntity<>("home post", HttpStatus.OK);
     }



}
