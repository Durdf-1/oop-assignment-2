public abstract class Vehicle {
    private String brand;
    protected int year;
    private final Engine engine;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.engine = new Engine();
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    void startVehicleEngine() {
        engine.start();
    }

    void stopVehicleEngine() {
        engine.stop();
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

}
