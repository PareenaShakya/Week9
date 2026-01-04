package Week9;


public class Payroll {
    public static void main(String[] args) 
    {

        PermanentEmployee pe =new PermanentEmployee(1, "Tom", 50000, 4000, 5000);

        ContractEmployee ce =new ContractEmployee(2, "Holly", 1400, 10);
        System.out.println("Permanent Employee:");
        pe.displayEmployee();
        System.out.println("Total Salary: " + pe.calculateTotalSalary());
        System.out.println("Contract Employee:");
        ce.displayEmployee();
        System.out.println("Total Salary: " + ce.calculateTotalSalary());
    }
}
