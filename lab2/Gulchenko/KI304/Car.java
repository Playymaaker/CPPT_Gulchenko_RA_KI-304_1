package lab2.Gulchenko.KI304;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Клас Машина описує предметну область "Автомобіль".
 * Складається з двигуна, коліс та бака.
 * 
 * @author
 * @version
 */
public class Car {
    private Engine engine;
    private Wheel wheels;
    private FuelTank fuelTank;
    private FileWriter logWriter;

    public Car() throws IOException {
        this(new Engine("Бензиновий", 120), new Wheel(16), new FuelTank(50));
    }

    public Car(Engine engine, Wheel wheels, FuelTank fuelTank) throws IOException {
        this.engine = engine;
        this.wheels = wheels;
        this.fuelTank = fuelTank;
        logWriter = new FileWriter("car_log.txt", true);
        log("Створено новий автомобіль");
    }

    public void startEngine() throws IOException {
        if (!engine.isRunning()) {
            engine.start();
            log("Двигун запущено");
        } else {
            log("Двигун вже працює");
        }
    }

    public void stopEngine() throws IOException {
        if (engine.isRunning()) {
            engine.stop();
            log("Двигун зупинено");
        } else {
            log("Двигун і так вимкнений");
        }
    }

    public void refuel(int liters) throws IOException {
        fuelTank.addFuel(liters);
        log("Заправлено " + liters + " л. Поточний рівень пального: " + fuelTank.getFuelLevel());
    }

    public void drive(int distance) throws IOException {
        if (!engine.isRunning()) {
            log("Не можна їхати — двигун вимкнений");
            return;
        }
        int consumption = distance / 10; // витрата 1л на 10 км
        if (fuelTank.getFuelLevel() >= consumption) {
            fuelTank.useFuel(consumption);
            log("Авто проїхало " + distance + " км. Залишок пального: " + fuelTank.getFuelLevel());
        } else {
            log("Недостатньо пального для поїздки");
        }
    }

    public void changeWheels(int newSize) throws IOException {
        wheels.setSize(newSize);
        log("Замінено колеса на розмір " + newSize);
    }

    public void showStatus() throws IOException {
        log("Стан авто: двигун " + (engine.isRunning() ? "працює" : "зупинений") +
                ", пальне: " + fuelTank.getFuelLevel() +
                " л, розмір коліс: " + wheels.getSize());
    }

    public void close() throws IOException {
        log("Закрито файл логів");
        logWriter.close();
    }

    private void log(String message) throws IOException {
        logWriter.write(LocalDateTime.now() + " - " + message + "\n");
        logWriter.flush();
    }
}

class Engine {
    private String type;
    private int power;
    private boolean running;

    public Engine(String type, int power) {
        this.type = type;
        this.power = power;
        this.running = false;
    }

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }
}

class Wheel {
    private int size;

    public Wheel(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}

class FuelTank {
    private int capacity;
    private int fuelLevel;

    public FuelTank(int capacity) {
        this.capacity = capacity;
        this.fuelLevel = 0;
    }

    public void addFuel(int liters) {
        fuelLevel = Math.min(capacity, fuelLevel + liters);
    }

    public void useFuel(int liters) {
        fuelLevel = Math.max(0, fuelLevel - liters);
    }

    public int getFuelLevel() {
        return fuelLevel;
    }
}
