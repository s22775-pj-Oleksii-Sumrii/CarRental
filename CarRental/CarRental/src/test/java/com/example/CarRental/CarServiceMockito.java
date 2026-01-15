package com.example.CarRental;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CarServiceMockito {
    @Mock
    private CarStorage carStorage; // "Atrapa" magazynu aut

    @Mock
    private RentalStorage rentalStorage; // "Atrapa" magazynu wypożyczeń

    @InjectMocks
    private CarService carService; // Serwis z wstrzykniętymi atrapami

    @Test
    void shouldRentCarWhenCarExistsAndIsAvailable() {
        // given
        String vin = "TEST_VIN";
        Car mockCar = new Car("Test", "Model", vin, Type.STANDARD);

        // Uczymy mocka: "jak ktoś zapyta o TEST_VIN, zwróć to auto"
        when(carStorage.findCarByVin(vin)).thenReturn(Optional.of(mockCar));

        // Uczymy mocka: "jak zapytają o wypożyczenia tego auta, zwróć pustą listę" (brak konfliktów)
        when(rentalStorage.findRentalByVin(vin)).thenReturn(Collections.emptyList());

        LocalDate start = LocalDate.now().plusDays(1);
        LocalDate end = LocalDate.now().plusDays(2);

        // when
        Rental result = carService.rentCar(100, vin, start, end);

        // then
        assertNotNull(result);
        assertEquals(100, result.getUser().getId());

        // Weryfikacja interakcji: Sprawdzamy, czy serwis kazał Storage zapisać wypożyczenie
        verify(rentalStorage, times(1)).addRental(any(Rental.class));
    }

    @Test
    void shouldThrowExceptionWhenCarNotFoundInStorage() {
        // given
        String vin = "UNKNOWN_VIN";

        // Uczymy mocka: "nie ma takiego auta"
        when(carStorage.findCarByVin(vin)).thenReturn(Optional.empty());

        // when & then
        assertThrows(RuntimeException.class, () ->
                carService.rentCar(1, vin, LocalDate.now().plusDays(1), LocalDate.now().plusDays(2))
        );

        // Upewniamy się, że NIE próbowano nic zapisać
        verify(rentalStorage, never()).addRental(any());
    }

    @Test
    void shouldThrowExceptionWhenEndDateIsBeforeStartDate() {
        // Testowanie samej walidacji dat (nie wymaga nawet mockowania danych z bazy)
        // given
        LocalDate start = LocalDate.now().plusDays(5);
        LocalDate end = LocalDate.now().plusDays(2); // Błąd logiczny

        // when & then
        // Metoda isAvailable jest wywoływana wewnątrz rentCar, ale tu testujemy logikę walidacji
        assertThrows(RuntimeException.class, () ->
                carService.estimatePrice("ANY_VIN", start, end)
        );
    }
}
