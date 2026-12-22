public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Aliya Nurlan", "KZ-482910");
        Driver driver2 = new Driver("Timur Akhmet", "KZ-910344");

        Car car = new Car("Toyota Camry", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2021, false);
        Truck truck = new Truck("Volvo FH", 2020, 18.5, 3);

        car.assignDriver(driver1);
        truck.assignDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.startEngine();
            vehicle.stopEngine();
            System.out.println("----------------------------");
        }
    }
}