
/**
 * This is the FullTime class which gets information 
 * about the employee's salary.
 * @author Megan Tran
 * @since 5/17/26
 * @version v1.0
 */
public class FullTime extends Employee
{
    private double salary;

    /**
     * This is the no arg constructor for objects of class FullTime.
     */
    public FullTime()
    {
        super();
        salary = 0.0;
    }
    
    /**
     * This is the parameterized constructor for objects of class FullTime.
     * @param name the name of the employee
     * @param hireYear the year they are hired
     * @param idNum the employee's id number
     * @param salary the employee's salary
     */
    public FullTime(String name, int hireYear, String idNum, double salary)
    {
        super(name,hireYear,idNum);
        this.salary = salary;
    }
    
    /**
     * This returns the salary information to the console.
     */
    public String toString()
    {
        String output = super.toString() + String.format("\nSalary: $%,.2f", salary);
        return output;
    }
    
    /**
     * This sets the salary.
     * @param salary sets the employee salary
     */
    public void setSalary(double salary)
    {
        this.salary = salary;
    }
}