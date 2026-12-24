public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        car.startEngine();
        car.displayInfo();
        car.stopEngine();

        motorcycle.startEngine();
        motorcycle.displayInfo();
        motorcycle.stopEngine();

        truck.startEngine();
        truck.displayInfo();
        truck.stopEngine();
    }
}
