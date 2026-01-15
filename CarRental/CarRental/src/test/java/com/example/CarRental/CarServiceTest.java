package com.example.CarRental;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarServiceTest {
    private CarService carService;
    private RentalStorage rentalStorage;
    private CarStorage carStorage;

    @BeforeEach
    void setUp() {
        // 1. Tworzymy prawdziwe obiekty Storage
        // CarStorage w konstruktorze dodaje już 3 domyślne auta (VIN123, VIN456, VIN789)
        carStorage = new CarStorage();
        rentalStorage = new RentalStorage();

        // 2. Wstrzykujemy prawdziwe zależności do serwisu
        carService = new CarService(carStorage, rentalStorage);
    }

    @Test
    void shouldRentCarAndSaveToStorage() {
        // given
        String vin = "VIN123"; // To auto istnieje w CarStorage (Toyota Corolla)
        LocalDate start = LocalDate.now().plusDays(1);
        LocalDate end = LocalDate.now().plusDays(3);

        // when
        Rental rental = carService.rentCar(1, vin, start, end);

        // then
        // Sprawdzamy, czy obiekt został zwrócony
        assertNotNull(rental);
        assertEquals(500.0 * 1 * 2, rental.getPrice()); // 500 * multiplier(1) * 2 dni

        // KLUCZOWE: Sprawdzamy czy w RentalStorage faktycznie pojawił się wpis
        List<Rental> storedRentals = rentalStorage.getAllRental();
        assertEquals(1, storedRentals.size());
        assertEquals(vin, storedRentals.get(0).getCar().getVin());
    }

    @Test
    void shouldFailToRentIfDatesOverlapIdeally() {
        // given
        String vin = "VIN456"; // BMW X5
        LocalDate start = LocalDate.now().plusDays(10);
        LocalDate end = LocalDate.now().plusDays(12);

        // Pierwsze wypożyczenie - udane
        carService.rentCar(1, vin, start, end);

        // when & then
        // Próba wypożyczenia tego samego auta w tym samym terminie przez kogoś innego
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            carService.rentCar(2, vin, start, end);
        });

        assertEquals("Car is not available in selected dates", exception.getMessage());
    }

    @Test
    void shouldEstimatePriceCorrectlyUsingRealCarData() {
        // given
        String vin = "VIN456"; // BMW X5, Type PREMIUM (multiplier 3.0)
        LocalDate start = LocalDate.now().plusDays(1);
        LocalDate end = LocalDate.now().plusDays(5); // 4 dni

        // when
        double price = carService.estimatePrice(vin, start, end);

        // then
        // 500 * 3.0 * 4 = 6000
        assertEquals(6000.0, price);
    }
}