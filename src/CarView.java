
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;

public class CarView extends JFrame implements Observer {
    public static final int X = 800;
    public static final int Y = 800;

    private final CarController carC;

    private final DrawPanel drawPanel = new DrawPanel(X, Y - 240);
    private final JPanel controlPanel = new JPanel();
    private final JPanel gasPanel = new JPanel();

    JSpinner gasSpinner;
    int gasAmount = 50;

    JLabel gasLabel = new JLabel("Amount of gas");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");

    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");
    JButton addCarButton = new JButton("Add car");
    JButton removeCarButton = new JButton("Remove car");

    // Constructor
    public CarView(String framename, CarController cc) {

        this.carC = cc;

        initComponents(framename);
    }

    // Update the drawing panel with the latest car positions
    public void updateView(List<Car> cars) {

        drawPanel.setCars(cars);
    }

    // Get the available horizontal movement space
    public int getMaxX() {
        return drawPanel.getMaxX();
    }

    // Get the available vertical movement space
    public int getMaxY() {
        return drawPanel.getMaxY();
    }

    // Initialize the graphical components
    
private void initComponents(String title) {

    this.setTitle(title);
    this.setLayout(new BorderLayout());

    // Drawing area
    this.add(drawPanel, BorderLayout.CENTER);

    // Gas spinner
    SpinnerModel spinnerModel =
            new SpinnerNumberModel(gasAmount, 0, 100, 1);

    gasSpinner = new JSpinner(spinnerModel);

    gasSpinner.addChangeListener(e -> {
        gasAmount = (int) ((JSpinner) e.getSource()).getValue();
    });

    gasPanel.setLayout(new BorderLayout());
    gasPanel.add(gasLabel, BorderLayout.NORTH);
    gasPanel.add(gasSpinner, BorderLayout.SOUTH);
    gasPanel.setPreferredSize(new Dimension(120, 200));

    // Control buttons
    controlPanel.setLayout(new GridLayout(2, 4));

    controlPanel.add(gasButton);
    controlPanel.add(turboOnButton);
    controlPanel.add(brakeButton);
    controlPanel.add(turboOffButton);
    controlPanel.add(leftButton);
    controlPanel.add(rightButton);
    controlPanel.add(addCarButton);
    controlPanel.add(removeCarButton);

    controlPanel.setBackground(Color.CYAN);

    // Start and stop buttons
    JPanel enginePanel = new JPanel(new GridLayout(2, 1));

    startButton.setBackground(Color.BLUE);
    startButton.setForeground(Color.GREEN);

    stopButton.setBackground(Color.RED);
    stopButton.setForeground(Color.BLACK);

    enginePanel.add(startButton);
    enginePanel.add(stopButton);
    enginePanel.setPreferredSize(new Dimension(160, 200));

    // Bottom control area
    JPanel bottomPanel = new JPanel(new BorderLayout());

    bottomPanel.add(gasPanel, BorderLayout.WEST);
    bottomPanel.add(controlPanel, BorderLayout.CENTER);
    bottomPanel.add(enginePanel, BorderLayout.EAST);

    bottomPanel.setPreferredSize(new Dimension(X, 200));

    this.add(bottomPanel, BorderLayout.SOUTH);

    // Button actions
    gasButton.addActionListener(e -> carC.gas(gasAmount));
    brakeButton.addActionListener(e -> carC.brake(gasAmount));

    startButton.addActionListener(e -> carC.startEngine());
    stopButton.addActionListener(e -> carC.stopEngine());

    leftButton.addActionListener(e -> carC.turnLeft());
    rightButton.addActionListener(e -> carC.turnRight());

    turboOnButton.addActionListener(e -> carC.turboOn());
    turboOffButton.addActionListener(e -> carC.turboOff());

    addCarButton.addActionListener(e -> carC.addCar());
    removeCarButton.addActionListener(e -> carC.removeCar());

    // Window settings
    this.pack();
    this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setVisible(true);
}

    @Override
    public void update(List<Car> cars) {
        updateView(cars);
    }
}
