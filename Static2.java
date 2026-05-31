    // Static block -- in using instance block or variables
// static block is called only once in program, irresective no of objects created

// static variables is shared by all objects -- if its same to more variables
// static vaiables are mainly called by classname


class Mobile{
    String brand;
    int price;       
    static String name;  

    static { // called only once and first
        name = "mobile phone";
        System.out.println("In static block");
    }

    public Mobile() {
        brand = "";
        price = 200;
        System.out.println("In constructor block");
    }

    public void show() {  // instance method
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class Static2 {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        Mobile.name = "smartphone";

        Mobile obj2 = new Mobile();

        obj1.show();
        // obj2.show();

        // we call also use class for name method by hiding all objects etc for calling class to execut static block 
        // Class.forName("Mobile");
    }
}
