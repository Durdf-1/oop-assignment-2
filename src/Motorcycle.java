public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        startVehicleEngine();
        System.out.println("Motorcycle engine started.");
    }

    @Override
    public void stopEngine() {
        stopVehicleEngine();
        System.out.println("Motorcycle engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle, has sidecar: " + hasSidecar);
    }
}
