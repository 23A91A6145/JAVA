
        // Inheritence 
//  Allows a class to inherit properties and methods from another class, enabling code reuse and hierarchy.
// single level inheritence

// Superclass (Parent)
class Animal {
    String name;
    public void eat() {
        System.out.println("I can eat");
    }
}

// Subclass (Child) that inherits from Animal
class Dog extends Animal {
    public void display() {
        System.out.println("My name is " + name);
    }
}

// Main class to test single-level inheritance
public class Main {
    public static void main(String[] args) {
        Dog labrador = new Dog();
        labrador.name = "Rohu";
        labrador.display();    // Output: My name is Rohu
        labrador.eat();        // Output: I can eat
    }
}
