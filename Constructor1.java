        // Constructors 
// constructor name shouls be class name, looks like methods   
// constructors do not have return types also not void
// for every object creation it will executes

// constructors are called autometically when object is created

class Human {
    private int age;
    private String name;

    // Constructor: name matches class, no return type
    public Human()  // Default constructor
    {
        age = 12;
        name = "john";   
        // System.out.println("In constructor");
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    // Corrected setter method name and parameter for name
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class Constructor1 {
    public static void main(String[] args) {
        Human obj = new Human();
        // Human obj1=new Human();

        // Corrected method calls with parentheses
        obj.setName("Cherry");
        obj.setAge(21);

        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
