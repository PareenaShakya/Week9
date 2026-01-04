package Week9;



public class Bike extends Vehicle 
{
    private int engineCapacity;

    public Bike(int vehicleId,String brand,double basePrice,int engineCapacity) 
    {
        super(vehicleId,brand,basePrice);
        this.engineCapacity=engineCapacity;
    }

    public double calculateFinalPrice() 
    {
        return basePrice+calculateTax();
    }

    public void displayBikeInfo() 
    {
        displayVehicleInfo();
        System.out.println("Engine Capacity: " + engineCapacity + "cc");
        System.out.println("Tax: " + calculateTax());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}
