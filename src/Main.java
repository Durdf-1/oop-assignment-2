public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver arman = new Driver("Arman Nurlanov", "KZ-102938");
        Driver dana = new Driver("Dana Sarsen", "KZ-564731");

        car.setDriver(arman);
        motorcycle.setDriver(dana);
        truck.setDriver(arman);

        car.startEngine();
        car.displayInfo();
        car.stopEngine();
        car.displayDriverInfo();

        motorcycle.startEngine();
        motorcycle.displayInfo();
        motorcycle.stopEngine();
        motorcycle.displayDriverInfo();

        truck.startEngine();
        truck.displayInfo();
        truck.stopEngine();
        truck.displayDriverInfo();
    }
}
