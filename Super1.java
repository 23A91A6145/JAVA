// Demonstration of super()
// By default, the first statement in a constructor is super()
// super() calls the constructor of the immediate superclass

class A {
    public A() {
        // super() is called implicitly here
        System.out.println("In A");
    }
    public A(int n) {
        // super() is called implicitly here
        System.out.println("In A integer");
    }
}

class B extends A {
    public B() { // default constructor
        // Calling A's default constructor
        super();
        System.out.println("In B");
    }
    public B(int n) { // parameterized constructor
        // Calls A's parameterized constructor
        super(n);
        System.out.println("In B integer");
    }
}

public class Super1 {
    public static void main(String[] args) {
        B obj = new B(4); // creates object of B with parameter
    }
}
