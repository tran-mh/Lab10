
/**
 * This is the Adjunt class which gets information about the
 * employees hourly wage, hours works, and calculates salary.
 * @author Megan Tran
 * @since 5/17/26
 * @version v1.0
 */
public class Adjunct extends Employee
{
    private double hours,hrRate;
    
    /**
     * This is the no arg constructor for objects of class Adjunct.
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }
    
    /**
     * This is the parameterized constructor for objects of class Adjunct.
     * @param name the name of the employee
     * @param hireYear the year they are hired
     * @param idNum the employee's id number
     * @param hours the hours worked
     * @param hrRate the hourly wage
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super(name,hireYear,idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }
    
    /**
     * This determines if two employees are the same person based on idNum.
     * @param o argument passed in to see if it matches idNum
     */
    public boolean equals (Object o){
        boolean isEqual = false;
        if (o != null && getClass()==o.getClass()){
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum))
                isEqual = true;
        }
        return isEqual;
    }
    
    /**
     * This calculates the salary.
     */
    public double getSalary()
    {
        return hours * hrRate;
    }
    
    /**
     * This returns the hourly wage information to the console.
     */
    public String toString()
    {
        String output = super.toString() + "\nHours: " + hours + String.format(", Hourly Rate: %.2f",hrRate) + String.format(", Salary: $%,.2f",getSalary());
        return output;
    }
}