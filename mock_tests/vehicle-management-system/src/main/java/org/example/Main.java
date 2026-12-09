
package org.example;

public class Main {

    public static void main(String[] args) {

        VehicleService service = new VehicleService();

        // Register vehicles
        service.addVehicle(
                new Vehicle(101, "Swift", "Maruti",
                        700000, 1500));

        service.addVehicle(
                new Vehicle(102, "Creta", "Hyundai",
                        1500000, 2500));

        service.addVehicle(
                new Vehicle(103, "Nexon", "Tata",
                        1200000, 2000));

        System.out.println("===== ALL VEHICLES =====");

        for (Vehicle vehicle : service.getAllVehicles()) {
            System.out.println(vehicle);
        }

        // Search vehicle
        System.out.println("\n===== SEARCH VEHICLE =====");

        Vehicle vehicle = service.getVehicle(101);
        System.out.println(vehicle);

        // Update vehicle
        System.out.println("\n===== UPDATE VEHICLE =====");

        service.updateVehicle(101, "Swift VXI", 750000);

        System.out.println(service.getVehicle(101));

        // Rent vehicle
        System.out.println("\n===== RENT VEHICLE =====");

        service.rentVehicle(102);

        System.out.println(
                "Vehicle Status: " +
                        service.getVehicle(102).getStatus());

        // Calculate rental cost
        System.out.println("\n===== RENTAL COST =====");

        double cost = service.calculateRentalCost(102, 5);

        System.out.println("Rental Cost: Rs. " + cost);

        // Return vehicle
        System.out.println("\n===== RETURN VEHICLE =====");

        service.returnVehicle(102);

        System.out.println(
                "Vehicle Status: " +
                        service.getVehicle(102).getStatus());

        // Delete vehicle
        System.out.println("\n===== DELETE VEHICLE =====");

        service.deleteVehicle(103);

        System.out.println(
                "Remaining Vehicles: " +
                        service.getAllVehicles().size());
    }
}
