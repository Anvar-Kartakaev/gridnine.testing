package com.gridnine.testing;

import java.util.List;

// Главный класс для запуска
public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("Все перелёты:");
        flights.forEach(System.out::println);

        // 1. Исключаем вылеты до текущего времени
        FlightFilter departureBeforeNowFilter = new DepartureBeforeNowFilter();
        List<Flight> filtered1 = departureBeforeNowFilter.filter(flights);
        System.out.println("\nПерелёты с вылетом после текущего момента:");
        filtered1.forEach(System.out::println);

        // 2. Исключаем сегменты с прилётом раньше вылета
        FlightFilter arrivalBeforeDepartureFilter = new ArrivalBeforeDepartureFilter();
        List<Flight> filtered2 = arrivalBeforeDepartureFilter.filter(flights);
        System.out.println("\nПерелёты без сегментов с прилётом раньше вылета:");
        filtered2.forEach(System.out::println);

        // 3. Исключаем перелёты с временем на земле > 2 часа
        FlightFilter groundTimeFilter = new GroundTimeMoreThanTwoHoursFilter();
        List<Flight> filtered3 = groundTimeFilter.filter(flights);
        System.out.println("\nПерелёты с временем на земле не более 2 часов:");
        filtered3.forEach(System.out::println);
    }
}