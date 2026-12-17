
import java.util.ArrayList;
import java.util.List;

public class CarModel implements Subject {

    private final ArrayList<Car> cars = new ArrayList<>();

    private final ArrayList<Observer> observers = new ArrayList<>();

    // Add a car to the simulation
    public void addCar(Car car) {
        cars.add(car);
    }

    // Remove a car from the simulation
    public void removeCar(Car car) {
        cars.remove(car);
    }

    // Return a copy of the car list
    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    // Update the movement of all cars
    public void update(int maxX, int maxY) {

        for (Car car : cars) {

            car.move();

            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            // Check car boundaries
            if (x < 0) {
                car.setX(0);
                turnAround(car);

            } else if (x > maxX) {
                car.setX(maxX);
                turnAround(car);
            } else if (y < 0) {
                car.setY(0);
                turnAround(car);

            } else if (y > maxY) {
                car.setY(maxY);
                turnAround(car);
            }
        }
        notifyObservers();
    }

    // Turn the car around when it reaches a boundary
    private void turnAround(Car car) {
        car.stopEngine();
        car.turnLeft();
        car.turnLeft();
        car.startEngine();
    }

    // Accelerate all cars
    public void gas(int amount) {
        double gas = (double) amount / 100;

        for (Car car : cars) {
            car.gas(gas);
        }
    }

    // Brake all cars
    public void brake(int amount) {
        double brake = (double) amount / 100;

        for (Car car : cars) {
            car.brake(brake);
        }
    }

    // Start all engines
    public void startEngine() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    // Stop all engines
    public void stopEngine() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    // Turn all cars left
    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    // Turn all cars right
    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    // Enable Saab turbo
    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOn();
            }
        }
    }

    // Disable Saab turbo
    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOff();
            }
        }
    }

    @Override
    public void addObserver(Observer observer)
    {
    observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
    observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(getCars());
        }
    }
}
