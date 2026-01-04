package Week9;



public class PermanentEmployee extends Employee 
{
    private double HRA;
    private double DA;

    public PermanentEmployee(int employeeId,String name,double basicSalary,double HRA,double DA) //HRA=House Rent Allowance & DA=Dearness Allowance
    {
        super(employeeId,name,basicSalary);
        this.HRA=HRA;
        this.DA=DA;
    }

    public double calculateTotalSalary() 
    {
        return basicSalary+HRA+DA+calculateBonus();
    }
}
