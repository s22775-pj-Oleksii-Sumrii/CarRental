package com.example.CarRental;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class CarStorage {
    private final List<Car> cars = new ArrayList<>();

    public CarStorage() {
        cars.add(new Car("Toyota", "Corolla", "VIN123", Type.ECONOMY));
        cars.add(new Car("BMW", "X5", "VIN456", Type.PREMIUM));
        cars.add(new Car("Audi", "A6", "VIN789", Type.STANDARD));
    }

    public List<Car> getAllCars(){
        return cars;
    }
    public void addCar(Car car){
        cars.add(car);
    }
    public Optional<Car> findCarByVin(String vin){
        return getAllCars()
                .stream()
                .filter(car -> car.getVin().equals(vin))
                .findFirst();
    }
}
