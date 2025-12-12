package solid.finocio.practicas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlightController {

    private Map<String, Flight> flights;

    public FlightController() {
        flights = new HashMap<String, Flight>();
    }

    public void addFlight(Flight flight) {
        Flight existingFlight = flights.get(flight.getReference());
        if (existingFlight != null) {
            throw new DuplicateFlightException();
        }
        flights.put(flight.getReference(), flight);
    }

    public Flight findFlightByReference(String reference) {
        Flight flight = flights.get(reference);
        if (flight == null) {
            throw new FlightNotFoundException();
        }

        return flight;
    }


    public List<Flight> searchFlightsByOrigin(String origin) {
        return flights.values().stream()
                .filter(flight -> flight.getOrigin().equalsIgnoreCase(origin))
                .collect(Collectors.toList());

    }

    public List<Flight> searchFlightsBetweenDates(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start and end dates cannot be null");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        return flights.values().stream()
                .filter(flight -> !flight.getDepartureTime().isBefore(start) &&
                        !flight.getDepartureTime().isAfter(end))
                .collect(Collectors.toList());
    }

    public void removeFlight(String reference) {
        Flight removed = flights.remove(reference);
        if (removed == null) {
            throw new FlightNotFoundException();
        }
    }

}