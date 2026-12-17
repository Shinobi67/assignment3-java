import javax.swing.*;

public class Volvo240Factory extends CarFactory
{
    @Override
    public Car createCar(){
        return new Volvo240();
    }
}
