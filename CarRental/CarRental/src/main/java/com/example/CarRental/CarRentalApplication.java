package com.example.CarRental;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;

@SpringBootApplication
public class CarRentalApplication {
	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(CarRentalApplication.class, args);


//                RentalStorage rentalStorage = context.getBean(RentalStorage.class);
//        rentalStorage.getAllRental().forEach(System.out::println);
//
//        RentalStorage rentalStorage = context.getBean(RentalStorage.class);
        CarService carService = context.getBean(CarService.class);
        carService.working();
//
//        try {
//            Rental rental = carService.rentCar(
//                    1,
//                    "VIN789",
//                    LocalDate.of(2026, 10, 12),
//                    LocalDate.of(2026, 10, 13)
//            );
//            System.out.println("Wypożyczenie udane: " + rental);
//            System.out.println("Cena wynajmu: " + rental.getPrice());
//        } catch (Exception e) {
//            System.out.println("Samochód niedostępny!");
//        }
//        try {
//            Rental rental1 = carService.rentCar(
//                    2,
//                    "VIN456",
//                    LocalDate.of(2026, 10, 14),
//                    LocalDate.of(2026, 10, 21)
//            );
//            System.out.println("Wypożyczenie udane: " + rental1);
//            System.out.println("Cena wynajmu: " + rental1.getPrice());
//        } catch (Exception e) {
//            System.out.println("Błąd wynajmu: " + e.getMessage());
//
//        System.out.println("Wszystkie wypożyczenia:");
//        rentalStorage.getAllRental().forEach(System.out::println);
//    }
    }
}

