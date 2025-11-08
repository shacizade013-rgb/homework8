package homework8;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CarRentalSystem {

    Set<Car> allCars = new HashSet<>();
    Set<Car> availableCars = new HashSet<>();

    Map<Customer, Car> activeRentals = new HashMap<>();
    Map<Car, LocalDateTime> rentalStartTimes = new HashMap<>();
    Map<Car, String> rentalHistory = new HashMap<>();

    public void addCar(Car car) {
        allCars.add(car);
        availableCars.add(car);
    }

    public void rentCar(Customer customer, Car car) {
        if (!availableCars.contains(car)) {
            System.out.println("Car is not available");
            return;
        }

        activeRentals.put(customer, car);
        LocalDateTime now = LocalDateTime.now();
        rentalStartTimes.put(car, now);
        availableCars.remove(car);

        System.out.println(customer.name + " rented " + car.model + " at " + now);
    }

    public void returnCar(Customer customer) {
        if (!activeRentals.containsKey(customer)) {
            System.out.println("This customer does not have an active rental");
            return;
        }

        Car car = activeRentals.get(customer);
        LocalDateTime start = rentalStartTimes.get(car);
        LocalDateTime end = LocalDateTime.now();

        Duration d = Duration.between(start, end);
        long hours = d.toHours();
        long days = hours / 24;

        System.out.println(customer.name + " returned " + car.model +
                " after " + days + " days (" + hours + " hours total)");

        rentalHistory.put(car, car.model + " was last returned at " + end);

        activeRentals.remove(customer);
        rentalStartTimes.remove(car);
        availableCars.add(car);
    }

    public void printActiveRentals() {
        System.out.println("\n Active Rentals:");

        for (Map.Entry<Customer, Car> entry : activeRentals.entrySet()) {
            Customer c = entry.getKey();
            Car car = entry.getValue();
            LocalDateTime start = rentalStartTimes.get(car);

            System.out.println(c.name + " -> " + car.model + " (rented at " + start + ")");
        }
    }

    public void printAvailableCars() {
        System.out.println("\n Available Cars:");
        for (Car car : availableCars) {
            System.out.println(car);
        }
    }

    public void printHistory() {
        System.out.println("\n Rental History:");
        for (String entry : rentalHistory.values()) {
            System.out.println(entry);
        }
    }
}
