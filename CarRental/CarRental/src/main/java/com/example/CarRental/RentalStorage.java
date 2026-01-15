package com.example.CarRental;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RentalStorage {
    private final List<Rental> rentals = new ArrayList<>();

    public void printAllRentals() {
        rentals.forEach(System.out::println);
    }

    public List<Rental> getAllRental(){
        return rentals;
    }
    public void addRental(Rental rental){
        rentals.add(rental);
    }
    public List<Rental> findRentalByVin(String vin) {
        return getAllRental()
                .stream()
                .filter(rental -> rental.getCar().getVin().equals(vin))
                .collect(Collectors.toList());
    }
}
