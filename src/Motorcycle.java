public class Motorcycle {
    String brand;
    int year;
    boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        this.brand = brand;
        this.year = year;
        this.hasSidecar = hasSidecar;
    }

    public void displayInfo() {
        System.out.println("Motorcycle: " + brand + ", year: " + year
                + ", has sidecar: " + hasSidecar);
    }
}
