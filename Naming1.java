        // Naming_conventions 
// camel case -- (showMyMarks) starts with small letter and combine words with capital
// snake case -- (show_my_marks) all are normal but words are seperated by underscores
// In java mostky we use camel case than snakecase


        // Namings
// class, interface -- (Calc,Runable )  starting letter is capital
// variable, methods -- (marks,show() )  all letters are small or camelcase
// constants -- (PIE, BRAND)  all letters are capital

// Naming conventions in Java:
// class and interface names start with uppercase (PascalCase)
// variable and method names start with lowercase (camelCase)
// constants are uppercase with underscores (UPPER_SNAKE_CASE)

interface Runnable {
    void runTask();
}

public class Naming1 implements Runnable {

    // Constants (final static)
    public static final double PI = 3.14159;
    public static final String BRAND = "OpenAI";

    // Instance variables
    int totalMarks;             // camelCase variable
    String studentName;         // camelCase variable

    // Constructor
    public Naming1(String name, int marks) {
        this.studentName = name;
        this.totalMarks = marks;
    }

    // Method - camelCase
    public void showMarks() {
        System.out.println(studentName + "'s total marks: " + totalMarks);
    }

    // Overriding interface method
    @Override
    public void runTask() {
        System.out.println("Running task with constant PI = " + PI);
    }

    // Main method to demonstrate
    public static void main(String[] args) {
        Naming1 student = new Naming1("John", 95);
        student.showMarks();
        student.runTask();
        System.out.println("Brand constant: " + BRAND);
    }
}
