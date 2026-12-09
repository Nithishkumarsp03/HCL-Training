
package org.example;

import java.util.*;

public class VehicleService {

    private final Map<Integer, Vehicle> vehicles = new HashMap<>();

    // 1. Add Vehicle
    public void addVehicle(Vehicle vehicle) {

        if (vehicle.getName() == null ||
                vehicle.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle name cannot be empty");
        }

        if (vehicle.getPrice() <= 0 ||
                vehicle.getRentPerDay() <= 0) {
            throw new IllegalArgumentException(
                    "Price and rent must be greater than zero");
        }

        if (vehicles.containsKey(vehicle.getId())) {
            throw new IllegalArgumentException(
                    "Vehicle ID already exists");
        }

        vehicles.put(vehicle.getId(), vehicle);
    }

    // 2. Find Vehicle
    public Vehicle getVehicle(int id) {

        Vehicle vehicle = vehicles.get(id);

        if (vehicle == null) {
            throw new NoSuchElementException(
                    "Vehicle not found: " + id);
        }

        return vehicle;
    }

    // 3. View All Vehicles
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }

    // 4. Update Vehicle
    public void updateVehicle(int id, String name, double price) {

        Vehicle vehicle = getVehicle(id);

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle name cannot be empty");
        }

        if (price <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than zero");
        }

        vehicle.setName(name);
        vehicle.setPrice(price);
    }

    // 5. Rent Vehicle
    public void rentVehicle(int id) {

        Vehicle vehicle = getVehicle(id);

        // INTENTIONAL BUG: Maintenance vehicles can also be rented.
        if (vehicle.getStatus() == VehicleStatus.RENTED) {
            throw new IllegalStateException(
                    "Vehicle is already rented");
        }

        vehicle.setStatus(VehicleStatus.RENTED);
    }

    // 6. Return Vehicle
    public void returnVehicle(int id) {

        Vehicle vehicle = getVehicle(id);

        if (vehicle.getStatus() != VehicleStatus.RENTED) {
            throw new IllegalStateException(
                    "Vehicle is not currently rented");
        }

        vehicle.setStatus(VehicleStatus.AVAILABLE);
    }

    // 7. Delete Vehicle
    public void deleteVehicle(int id) {

        Vehicle vehicle = getVehicle(id);

        if (vehicle.getStatus() == VehicleStatus.RENTED) {
            throw new IllegalStateException(
                    "Cannot delete a rented vehicle");
        }

        vehicles.remove(id);
    }

    // 8. Calculate Rental Cost
    public double calculateRentalCost(int id, int days) {

        if (days <= 0) {
            throw new IllegalArgumentException(
                    "Rental days must be greater than zero");
        }

        Vehicle vehicle = getVehicle(id);

        return vehicle.getRentPerDay() * days;
    }
}
