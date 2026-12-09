
package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class VehicleServiceTest {

    private VehicleService service;

    @BeforeEach
    void setUp() {

        service = new VehicleService();

        service.addVehicle(
                new Vehicle(101, "Swift", "Maruti",
                        700000, 1500));

        service.addVehicle(
                new Vehicle(102, "Creta", "Hyundai",
                        1500000, 2500));

        service.addVehicle(
                new Vehicle(103, "Nexon", "Tata",
                        1200000, 2000));
    }

    @Test
    void shouldAddVehicle() {

        service.addVehicle(
                new Vehicle(104, "Thar", "Mahindra",
                        1800000, 3000));

        assertEquals(4, service.getAllVehicles().size());
    }

    @Test
    void shouldFindVehicle() {

        Vehicle vehicle = service.getVehicle(101);

        assertEquals("Swift", vehicle.getName());
        assertEquals("Maruti", vehicle.getBrand());
    }

    @Test
    void shouldUpdateVehicle() {

        service.updateVehicle(101, "Swift VXI", 750000);

        Vehicle vehicle = service.getVehicle(101);

        assertEquals("Swift VXI", vehicle.getName());
        assertEquals(750000, vehicle.getPrice());
    }

    @Test
    void shouldRentVehicle() {

        service.rentVehicle(101);

        assertEquals(
                VehicleStatus.RENTED,
                service.getVehicle(101).getStatus()
        );
    }

    @Test
    void shouldReturnVehicle() {

        service.rentVehicle(101);
        service.returnVehicle(101);

        assertEquals(
                VehicleStatus.AVAILABLE,
                service.getVehicle(101).getStatus()
        );
    }

    @Test
    void shouldCalculateRentalCost() {

        double cost = service.calculateRentalCost(101, 5);

        assertEquals(7500, cost);
    }

    @Test
    void shouldDeleteVehicle() {

        service.deleteVehicle(101);

        assertEquals(2, service.getAllVehicles().size());

        assertThrows(
                NoSuchElementException.class,
                () -> service.getVehicle(101)
        );
    }

    @Test
    void shouldRejectDuplicateVehicleId() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addVehicle(
                        new Vehicle(101, "BMW", "BMW",
                                5000000, 5000))
        );
    }

    @Test
    void shouldRejectInvalidVehiclePrice() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addVehicle(
                        new Vehicle(104, "Test", "Brand",
                                -100, 1000))
        );
    }

    // INTENTIONALLY FAILING TEST
    @Test
    void shouldNotRentVehicleUnderMaintenance() {

        service.getVehicle(101)
                .setStatus(VehicleStatus.MAINTENANCE);

        assertThrows(
                IllegalStateException.class,
                () -> service.rentVehicle(101)
        );
    }
}
