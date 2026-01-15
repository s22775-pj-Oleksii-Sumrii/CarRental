package com.example.CarRental;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class CarService {

    private final CarStorage carStorage;
    private final RentalStorage rentalStorage;
    // Wstrzykiwanie zależności - dla tego żeby CarServ automatyczie dostarczać gotowe obiekty z zadeklarowanych klass
    public CarService(CarStorage carStorage, RentalStorage rentalStorage) {
        this.carStorage = carStorage;
        this.rentalStorage = rentalStorage;
    }

    public boolean isAvailable(String vin, LocalDate newStart, LocalDate newEnd) {
        //Walidujemy daty
        if (newStart.isBefore(LocalDate.now()) || newEnd.isBefore(LocalDate.now())) {
            return false; // Warunek, dzięki któremu nie możemy rezerwować w przeszłości
        }
        if (newEnd.isBefore(newStart)) {
            return false; // data końcowa nie może być wcześniej daty początkowej
        }

        List<Rental> rentalsForVin = rentalStorage.findRentalByVin(vin);

        return rentalsForVin.stream()
                .noneMatch(existing -> isOverlapping(newStart, newEnd, existing.getStartRental(), existing.getEndRental()));
    // Metoda strumieniowa, która zwraca false, jeżeli Overlapping zwróci true
    }

    private boolean isOverlapping(LocalDate start1, LocalDate end1, LocalDate start2, LocalDate end2) {
        return !start1.isAfter(end2) && !end1.isBefore(start2);
    }

    public Rental rentCar(int userId, String vin, LocalDate startDate, LocalDate endDate) {
        Car carByVin = carStorage.findCarByVin(vin)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (isAvailable(vin, startDate, endDate)) {
            double price = estimatePrice(vin, startDate, endDate);
            Rental rental = new Rental(new User(userId), carByVin, startDate, endDate, price);
            rentalStorage.addRental(rental);
            return rental;
        } else {
            throw new RuntimeException("Car is not available in selected dates");
        }
    }

    public double estimatePrice(String vin, LocalDate startDate, LocalDate endDate) {
        Car car = carStorage.findCarByVin(vin).orElseThrow();
        double multiplier = car.getType().getMultiplier();

        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);

        if (daysBetween < 0) {
            throw new RuntimeException("End date cannot be before start date");
        }
        return 500 * multiplier * daysBetween;
    }

    public void working(){
        try {
            Rental rental = rentCar(
                    1,
                    "VIN789",
                    LocalDate.of(2026, 10, 12),
                    LocalDate.of(2026, 10, 13)
            );
            System.out.println("Wypożyczenie udane: " + rental);
            System.out.println("Cena wynajmu: " + rental.getPrice());
        } catch (Exception e) {
            System.out.println("Samochód niedostępny!");
        }

        try {
            Rental rental = rentCar(
                    2,
                    "VIN456",
                    LocalDate.of(2026, 10, 12),
                    LocalDate.of(2026, 10, 13)
            );
            System.out.println("Wypożyczenie udane: " + rental);
            System.out.println("Cena wynajmu: " + rental.getPrice());
        } catch (Exception e) {
            System.out.println("Samochód niedostępny!");
        }

    }
}