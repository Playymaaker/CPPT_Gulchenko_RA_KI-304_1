package lab2.Gulchenko.KI304;

/**
 * Драйвер для тестування класу Машина
 */
public class CarTest {
    public static void main(String[] args) {
        try {
            Car car = new Car();
            car.showStatus();
            car.refuel(30);
            car.startEngine();
            car.drive(50);
            car.changeWheels(18);
            car.drive(200);
            car.stopEngine();
            car.showStatus();
            car.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
