        // Encapsulation  -- getters and setters
// Hide the internal details of your classes, exposing only what is necessary to the outside world.
// we also pass our data  using methods

class Human
{
    private int age;            // only accessed in same class
    private String name;        // only accessed in same class
    
    // Methods for accessing (getters) and modifying (setters) the private variables
    public int getAge()
    {
        return age;
    }
    public String getName()
    {
        return name;
    }
    public void setAge(int a)
    {
        age = a;
    }
    public void setName(String n)
    {
        name = n;
    }
}

public class Encapsulation2 {
    public static void main(String[] args) {
        Human obj = new Human();
        obj.setAge(20);             // call setter method with parentheses
        obj.setName("naveen");      // call setter method with parentheses

        // Accessing private variables via getters and printing out
        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
