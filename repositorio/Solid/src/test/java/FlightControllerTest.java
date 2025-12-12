import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import solid.finocio.practicas.DuplicateFlightException;
import solid.finocio.practicas.Flight;
import solid.finocio.practicas.FlightController;
import solid.finocio.practicas.FlightNotFoundException;

import javax.swing.plaf.PanelUI;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FlightControllerTest {

    private FlightController flightController;

    @BeforeEach
    public void setUp(){
        flightController = new FlightController();
    }

    @Test
    public void givenEmptyFlightController_whenFlightAdded_thenGetByReferenceReturnsFlight(){
        LocalDate date = LocalDate.of(2021, 1, 1);
        LocalTime time = LocalTime.of(10, 30);
        Flight flight = new Flight("1", LocalDateTime.of(date, time), "Madrid", "Barcelona" );

        flightController.addFlight(flight);

        assertEquals(flight, flightController.findFlightByReference("1"));

    }

    @Test
    public void givenEmptyFlightController_whenGetByReference_thenThrowFlightNotFoundException(){
        assertThrows(FlightNotFoundException.class, () -> {
            flightController.findFlightByReference("1");
        });
    }

    @Test
    public void givenFlightControllerWithFlight_whenSameFlightAdded_thenThrowDuplicateFlightException(){
        LocalDate date = LocalDate.of(2021, 1, 1);
        LocalTime time = LocalTime.of(10, 30);
        Flight flight = new Flight("1", LocalDateTime.of(date, time), "Madrid", "Barcelona" );

        flightController.addFlight(flight);

        assertThrows(DuplicateFlightException.class, () -> {
            flightController.addFlight(flight);
        });

    }

    @Test
    public void givenExistingOrigin_whenSearchFlights_thenReturnResults() {
        // Given
        LocalDate date = LocalDate.of(2021, 1, 1);
        LocalTime time = LocalTime.of(10, 30);

        Flight flight1 = new Flight("1", LocalDateTime.of(date, time), "Madrid", "Barcelona");
        Flight flight2 = new Flight("2", LocalDateTime.of(date, time), "Madrid", "Paris");
        Flight flight3 = new Flight("3", LocalDateTime.of(date, time), "London", "Madrid");

        flightController.addFlight(flight1);
        flightController.addFlight(flight2);
        flightController.addFlight(flight3);

        // When
        List<Flight> results = flightController.searchFlightsByOrigin("Madrid");

        // Then
        assertEquals(2, results.size());
        assertTrue(results.contains(flight1));
        assertTrue(results.contains(flight2));
        assertFalse(results.contains(flight3));
    }

    @Test
    public void givenExistingDestination_whenSearchFlights_thenReturnResults() {
        // Given
        Flight flight1 = new Flight("1", LocalDateTime.of(2025, 12, 15, 10, 0), "Madrid", "Paris");
        Flight flight2 = new Flight("2", LocalDateTime.of(2025, 12, 16, 15, 0), "London", "Berlin");
        Flight flight3 = new Flight("3", LocalDateTime.of(2025, 12, 17, 20, 0), "NYC", "LA");

        flightController.addFlight(flight1);
        flightController.addFlight(flight2);
        flightController.addFlight(flight3);

        LocalDateTime start = LocalDateTime.of(2025, 12, 15, 0, 0);
        LocalDateTime end   = LocalDateTime.of(2025, 12, 16, 23, 59);

        // When
        List<Flight> results = flightController.searchFlightsBetweenDates(start, end);

        // Then
        assertEquals(2, results.size());
        assertTrue(results.contains(flight1));
        assertTrue(results.contains(flight2));
        assertFalse(results.contains(flight3));
    }

    @Test
    public void givenExistingFlight_whenRemoveFlight_thenFlightIsDeleted() {
        // Given
        Flight flight = new Flight("1", LocalDateTime.of(2025, 12, 15, 10, 0), "Madrid", "Paris");
        flightController.addFlight(flight);

        // When
        flightController.removeFlight("1");

        // Then
        assertThrows(FlightNotFoundException.class, () -> flightController.findFlightByReference("1"));
    }

    @Test
    public void givenNonExistingFlight_whenRemoveFlight_thenThrowFlightNotFoundException() {
        // Given: flightController vacío

        // When & Then
        assertThrows(FlightNotFoundException.class, () -> flightController.removeFlight("999"));
    }
}


