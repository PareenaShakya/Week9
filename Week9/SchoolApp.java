package Week9;


public class SchoolApp 
{
    public static void main(String[] args) 
    {
        Teacher teacher=new Teacher(1, "Tom", 35000, "Programming", 20000);
        Staff staff=new Staff(2, "John", 160, 150);
        System.out.println("Teacher Annual Salary: " + teacher.calculateAnnualSalary());
        System.out.println("Staff Salary: " + staff.calculateSalary());
        System.out.println("College Name: " + Person.collegeName);
    }
}
