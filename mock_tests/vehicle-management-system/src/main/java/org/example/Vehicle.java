
package org.example;

public class Vehicle {

    private int id;
    private String name;
    private String brand;
    private double price;
    private double rentPerDay;
    private VehicleStatus status;

    public Vehicle(int id, String name, String brand,
                   double price, double rentPerDay) {

        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.rentPerDay = rentPerDay;
        this.status = VehicleStatus.AVAILABLE;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "Vehicle {" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                ", rentPerDay=" + rentPerDay +
                ", status=" + status +
                '}';
    }
}
