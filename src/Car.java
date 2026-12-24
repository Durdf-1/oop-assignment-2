public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        startVehicleEngine();
        System.out.println("Car engine started.");
    }

    @Override
    public void stopEngine() {
        stopVehicleEngine();
        System.out.println("Car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car, doors: " + doors + ", fuel: " + fuelType);
    }
}
