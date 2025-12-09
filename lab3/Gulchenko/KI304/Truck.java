package lab3.Gulchenko.KI304;

import java.io.IOException;

/**
 * Клас Truck реалізує вантажну машину.
 * Успадковує Car та реалізує інтерфейс Loadable.
 * 
 * @author
 * @version 1.0
 */
public class Truck extends Car implements Loadable {
    private int maxLoad;
    private int currentLoad;

    public Truck(Engine engine, Wheel wheels, FuelTank fuelTank, int maxLoad) throws IOException {
        super(engine, wheels, fuelTank);
        this.maxLoad = maxLoad;
        this.currentLoad = 0;
        log("Створено вантажну машину з максимальною вантажопідйомністю " + maxLoad + " кг");
    }

    @Override
    public void drive(int distance) throws IOException {
        if (!engine.isRunning()) {
            log("Не можна їхати — двигун вимкнений");
            return;
        }
        int consumption = (distance / 10) + (currentLoad / 100);
        if (fuelTank.getFuelLevel() >= consumption) {
            fuelTank.useFuel(consumption);
            log("Вантажівка проїхала " + distance + " км з вантажем " + currentLoad +
                    " кг. Залишок пального: " + fuelTank.getFuelLevel());
        } else {
            log("Недостатньо пального для поїздки");
        }
    }

    @Override
    public void loadCargo(int weight) {
        if (currentLoad + weight <= maxLoad) {
            currentLoad += weight;
            try {
                log("Завантажено " + weight + " кг. Поточний вантаж: " + currentLoad);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                log("Неможливо завантажити " + weight + " кг. Перевищення вантажопідйомності!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void unloadCargo() {
        try {
            log("Розвантажено " + currentLoad + " кг");
        } catch (IOException e) {
            e.printStackTrace();
        }
        currentLoad = 0;
    }
}
