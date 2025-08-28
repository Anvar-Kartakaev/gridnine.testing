package com.gridnine.testing;

import java.util.List;

// Интерфейс фильтра перелётов
interface FlightFilter {
    List<Flight> filter(List<Flight> flights);
}