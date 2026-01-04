package Week9;


public class VehicleApp 
{
    public static void main(String[] args) 
    {
        Car car = new Car(100, "Toyota", 1800000, 4, "Petrol");
        Bike bike = new Bike(110, "Yamaha", 240000, 140);
        car.displayCarInfo();
        bike.displayBikeInfo();
    }
}
