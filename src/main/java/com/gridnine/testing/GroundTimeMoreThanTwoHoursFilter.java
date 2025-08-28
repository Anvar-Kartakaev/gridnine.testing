package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

// Фильтр времени на земле > 2 часа
class GroundTimeMoreThanTwoHoursFilter implements FlightFilter {
    private static final Duration MAX_GROUND_TIME = Duration.ofHours(2);

    @Override
    public List<Flight> filter(List<Flight> flights) {
        return flights.stream()
                .filter(flight -> {
                    List<Segment> segments = flight.getSegments();
                    for (int i = 0; i < segments.size() - 1; i++) {
                        LocalDateTime arrival = segments.get(i).getArrivalDate();
                        LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();
                        Duration groundTime = Duration.between(arrival, nextDeparture);
                        if (groundTime.compareTo(MAX_GROUND_TIME) > 0) {
                            return false; // исключаем
                        }
                    }
                    return true;
                })
                .collect(Collectors.toList());
    }
}