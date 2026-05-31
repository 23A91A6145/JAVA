    // Static variables 
// static variables is shared by all objects
// static vaiables are mainly called by classname


class Mobile{
    String brand;
    int price;       // instance variables - declared her
    static String name;  

    public void show()  // inside method are called local variables
    {
        System.out.println(brand + " :" + price + " : " + name);
    }
}
public class Static1 {
    public static void main(String[] args) {
        Mobile obj1= new Mobile();
        obj1.brand="Apple";
        obj1.price=1500;
        Mobile.name="smartphone";

        Mobile obj2= new Mobile();
        obj2.brand="Samsung";
        obj2.price=1700;
        Mobile.name="smartphone";

        //obj2.name="phone" -- used to change ,but less cases
        obj1.show();
        obj2.show();
    }
}
