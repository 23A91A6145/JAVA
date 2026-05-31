// Anonymous objects 
// Created without explicitly declaring a variable to hold them.

public class Anonymous1 {

    public void show() {
        System.out.println("Object created in Anonymous.show()");
    }

    public static void main(String[] args) {
        new Anonymous1().show(); // Anonymous object creation and method call
    }
}