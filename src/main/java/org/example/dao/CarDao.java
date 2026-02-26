package org.example.dao;

import org.example.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CarDao extends JpaRepository<Car, Integer> {
    List<Car> findByPower(int power);
    List<Car> findByProducer(String producer);
}
