import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        VehicleParameters manager = new VehicleParameters();
        VehicleFactory factory = manager.getFactory();
        if (factory != null) {
            IVehicle vehicle = factory.CreateVehicle();
            vehicle.Drive();
            vehicle.Refuel();
        }
    }
}

interface IVehicle {
    public void Drive();
    public void Refuel();
}

class Car implements IVehicle {
    String mark;
    String model;
    String fuelType;

    public Car(String mark, String model, String fuelType) {
        this.mark = mark;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void Drive() {
        System.out.println(mark + " moving");
    }

    @Override
    public void Refuel() {
        System.out.println(mark + " refueling");
    }
}

class Motorcycle implements IVehicle {
    String motoType;
    Double volume;

    public Motorcycle(String motoType, Double volume) {
        this.motoType = motoType;
        this.volume = volume;
    }

    @Override
    public void Drive() {
        System.out.println(motoType + " moving");
    }

    @Override
    public void Refuel() {
        System.out.println(motoType + " refueling");
    }
}

class Truck implements IVehicle {
    double capacity;
    int axiesNumber;

    public Truck(double capacity, int axiesNumber) {
        this.capacity = capacity;
        this.axiesNumber = axiesNumber;
    }

    @Override
    public void Drive() {
        System.out.println(capacity + " moving");
    }

    @Override
    public void Refuel() {
        System.out.println(capacity + " refueling");
    }
}

class Bus implements IVehicle {
    int seatCount;

    public Bus(int seatCount) {
        this.seatCount = seatCount;
    }

    @Override
    public void Drive() {
        System.out.println("Bus with " + seatCount + " seats is moving");
    }

    @Override
    public void Refuel() {
        System.out.println(seatCount + " refueling");
    }
}

interface VehicleFactory {
    IVehicle CreateVehicle();
}

class CarFactory implements VehicleFactory {
    String mark;
    String model;
    String fuelType;

    public CarFactory(String mark, String model, String fuelType) {
        this.mark = mark;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Car(mark, model, fuelType);
    }
}

class MotorcycleFactory implements VehicleFactory {
    String motoType;
    Double volume;

    public MotorcycleFactory(String motoType, Double volume) {
        this.motoType = motoType;
        this.volume = volume;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Motorcycle(motoType, volume);
    }
}

class TruckFactory implements VehicleFactory {
    double capacity;
    int axiesNumber;

    public TruckFactory(double capacity, int axiesNumber) {
        this.capacity = capacity;
        this.axiesNumber = axiesNumber;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Truck(capacity, axiesNumber);
    }
}

class BusFactory implements VehicleFactory {
    int seatCount;

    public BusFactory(int seatCount) {
        this.seatCount = seatCount;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Bus(seatCount);
    }
}
class VehicleParameters {
    Scanner scanner = new Scanner(System.in);
    public VehicleFactory getFactory() {
        System.out.println("1 - Car, 2 - Motorcycle, 3 - Truck, 4 - Bus:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice == 1) {
            System.out.println("mark:");
            String mark = scanner.nextLine();
            System.out.println("model:");
            String model = scanner.nextLine();
            System.out.println("fuelType:");
            String fuelType = scanner.nextLine();
            return new CarFactory(mark, model, fuelType);
        }
        if (choice == 2) {
            System.out.println("motoType:");
            String motoType = scanner.nextLine();
            System.out.println("volume:");
            Double volume = scanner.nextDouble();
            return new MotorcycleFactory(motoType, volume);
        }
        if (choice == 3) {
            System.out.println("capacity:");
            double capacity = scanner.nextDouble();
            System.out.println("axiesNumber:");
            int axiesNumber = scanner.nextInt();
            return new TruckFactory(capacity, axiesNumber);
        }
        if (choice == 4) {
            System.out.println("seatCount:");
            int seatCount = scanner.nextInt();
            return new BusFactory(seatCount);
        }
        return null;
    }
}

