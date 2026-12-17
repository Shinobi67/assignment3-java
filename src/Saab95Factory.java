public class Saab95Factory extends CarFactory
{
    @Override
    public Car createCar(){
        return new Saab95();
    }
}
