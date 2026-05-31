        // Constructor 
// Constructor: name matches class, no return type
// parameter constructors -- declaring parameters inside the constructor


class Human {
    private int age;
    private String name;

    // Default constructor
    public Human() {
        age = 12;
        name = "John";
    }

    // Parameterized constructor
    public Human(int a, String n) {
        age = a;  // we can also use this like this.age=age
        name = n;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class Constructor2 {
    public static void main(String[] args) {
        Human obj = new Human();               // Calls default constructor
        Human obj1 = new Human(17, "Naveen");  // Calls parameterized constructor

        System.out.println(obj.getName() + " : " + obj.getAge());
        System.out.println(obj1.getName() + " : " + obj1.getAge());
    }
}
