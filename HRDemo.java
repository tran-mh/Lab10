
/**
 * This is the Driver for the
 * @author Megan Tran
 * @since 5/17/26
 * @version v1.0
 */
public class HRDemo
{
    public static void main (String[] args)
    {
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);
        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIDNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);
        Person[] staff = {fred, barney, wilma, betty, wilma2};
        int index = 1;
        for(Person people:staff)
        {
            System.out.println("Employee" + index + "\n" + people + "\n");
            index++;
        }
        System.out.println("wilma and wilma2 are the same person: " + wilma.equals(wilma2) + "\n");
        wilma.setName("Slate, Wilma");
        index = 1;
        Person[] staff2 = {fred, barney, wilma, betty};
        for(Person people:staff2)
        {
            System.out.println("Employee" + index + "\n" + people + "\n");
            index++;
        }
    }
}