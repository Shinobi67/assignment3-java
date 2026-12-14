
import javax.swing.SwingUtilities;

public class CarApplication {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create the model
            CarModel model = new CarModel();

            // Add cars to the model
            model.addCar(new Volvo240());

            Saab95 saab = new Saab95();
            saab.setX(200);

            model.addCar(saab);

            // Create the controller
            CarController controller = new CarController(model);

            // Create the view
            CarView view = new CarView("CarSim 1.0", controller);

            // Connect the view to the controller
            controller.setView(view);

            // Start the simulation
            controller.startTimer();
        });
    }
}
