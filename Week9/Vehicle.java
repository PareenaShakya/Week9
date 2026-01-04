package Week9;



public class Vehicle 
{
    protected int vehicleId;
    protected String brand;
    protected double basePrice;
    
    public Vehicle(int vehicleId,String brand,double basePrice) 
    {
        this.vehicleId=vehicleId;
        this.brand=brand;
        this.basePrice=basePrice;
    }
    
    public void displayVehicleInfo() 
    {
        System.out.println("Vehicle ID: " + this.vehicleId);
        System.out.println("Brand: " + this.brand);
        System.out.println("Base Price: " + this.basePrice);
    }
    
    public double calculateTax() 
    {
        return basePrice*0.10;
    }
}
