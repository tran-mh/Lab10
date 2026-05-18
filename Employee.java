
/**
 * This is the Employee class which gets the hire year 
 * and ID number of the person.
 * @author Megan Tran
 * @since 5/17/26
 * @version v1.0
 */
public class Employee extends Person
{
    private int hireYear;
    String idNum;

    /**
     * This is the no arg constructor for objects of class Employee.
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * This is the parameterized constructor for objects of class Employee.
     * @param name the name of the employee
     * @param hireYear the year they are hired
     * @param idNum the employee's id number
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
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
     * This returns the number of service years based on hireYear.
     */
    public int getServiceYears()
    {
        return CURRENT_YEAR - hireYear;
    }
    
    /**
     * This sets the hireYear.
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }
    
    /**
     * This sets the idNum.
     */
    public void setIDNum(String idNum)
    {
        this.idNum = idNum;
    }
    
    /**
     * This returns the hireYear.
     */
    public int getHireYear()
    {
        return hireYear;
    }
    
    /**
     * This returns the idNum.
     */
    public String getIDNum()
    {
        return idNum;
    }

    /**
     * This overrides toString to display information from Employee class.
     */
    public String toString()
    {
        String output = super.toString() + "\nID Number: " + idNum + "\nYear Hired: " + hireYear +
        ", Years Of Service: " + getServiceYears();
        return output;
    }
}