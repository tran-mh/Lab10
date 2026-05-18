
/**
 * This is the Person class which creates a name for a person.
 * @author Megan Tran
 * @since 5/17/26
 * @version v1.0
 */
public class Person
{
    private String name;
    public static final int CURRENT_YEAR = 2025;
    
    /**
     * This is the constructor for objects of the Person class.
     */
    public Person()
    {
        name = "No name yet";
    }
    
    /**
     * This is the constructor for objects with a given name.
     * @param name the name of the person
     */
    public Person(String name)
    {
        this.name = name;
    }
    
    /**
     * This is the name of the person.
     * @param name sets the name of the person
     */
    public void setName(String name)
    {
        this.name = name;
    }
    
    /**
     * This returns the name.
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * This displays the name to the console.
     */
    public String toString()
    {
        String output = "Name: " + name;
        return output;
    }
}