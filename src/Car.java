public class Car {
    String brand;
    int year;
    int doors;
    String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        this.brand = brand;
        this.year = year;
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public void displayInfo() {
        System.out.println("Car: " + brand + ", year: " + year
                + ", doors: " + doors + ", fuel: " + fuelType);
    }
}
