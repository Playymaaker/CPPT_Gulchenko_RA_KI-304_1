package lab3.Gulchenko.KI304;

public class TruckTest {
    public static void main(String[] args) {
        try {
            Truck truck = new Truck(new Engine("Дизельний", 200),
                    new Wheel(20),
                    new FuelTank(150),
                    5000);
            truck.showStatus();
            truck.refuel(100);
            truck.startEngine();
            truck.loadCargo(2000);
            truck.drive(50);
            truck.loadCargo(3500);
            truck.unloadCargo();
            truck.drive(200);
            truck.stopEngine();
            truck.showStatus();
            truck.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
