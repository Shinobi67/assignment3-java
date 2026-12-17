
import javax.swing.Timer;

public class CarController {

    // Updates the simulation 20 times per second
    private final int delay = 50;

    private final Timer timer;

    private final CarModel model;
    private CarView view;

    public CarController(CarModel model) {
        this.model = model;

        timer = new Timer(delay, e -> updateSimulation());
    }

    /// @param view
    // Connect the view to the controller
    public void setView(CarView view) {

        this.view = view;
        model.addObserver(view);
    }

    // Start the simulation timer
    public void startTimer() {
        timer.start();
    }

    // Stop the simulation timer
    public void stopTimer() {
        timer.stop();
    }

    // Update the model and refresh the view
    private void updateSimulation() {

        if (view == null) {
            return;
        }

        model.update(view.getMaxX(), view.getMaxY());


    }

    // Forward user actions to the model

    public void gas(int amount) {
        model.gas(amount);
    }

    public void brake(int amount) {
        model.brake(amount);
    }

    public void startEngine() {
        model.startEngine();
    }

    public void stopEngine() {
        model.stopEngine();
    }

    public void turnLeft() {
        model.turnLeft();
    }

    public void turnRight() {
        model.turnRight();
    }

    public void turboOn() {
        model.turboOn();
    }

    public void turboOff() {
        model.turboOff();
    }

    public void addCar() {
        if (model.getCars().size() < 10) {
            Factory factory = new Factory();
            Car car = factory.createVolvo();
            int count = model.getCars().size();

            car.setX((count % 5) * 140);
            car.setY((count / 5) * 100);

            model.addCar(car);
        }
    }
    public void removeCar() {
        if (!model.getCars().isEmpty()) {
            model.removeCar(model.getCars().getLast());
        }
    }
}
