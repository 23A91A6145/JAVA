        // Static methods 
// we can call also call static methods by class name


class Mobile{
    String brand;
    int price;       
    static String name;  

    public void show()      
    {
        System.out.println(brand + " :" + price + " : " + name);
    }
    // we cant use non static vaiable inside static method directly
    public static void show1(Mobile obj)
    {
        System.out.println(obj.brand + " :" + obj.price + " : " + obj.name);
    }
}
public class Static3 {
    public static void main(String[] args) {
        Mobile obj1= new Mobile();
        obj1.brand="Apple";
        obj1.price=1500;
        Mobile.name="smartphone";

        Mobile obj2= new Mobile();
        obj2.brand="Samsung";
        obj2.price=1700;
        Mobile.name="smartphone";

        Mobile.name="phone";
        
        obj1.show();
        obj2.show();

        Mobile.show1(obj1);
    }
}

