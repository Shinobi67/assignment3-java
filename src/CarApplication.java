
import javax.swing.SwingUtilities;

public class CarApplication {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CarModel model = new CarModel();

            CarFactory volvoFactory = new Volvo240Factory();
            CarFactory saabFactory = new Saab95Factory();

            model.addCar(volvoFactory.createCar());
            Car saab = saabFactory.createCar();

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
