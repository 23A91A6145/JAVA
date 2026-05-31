        // Objects 
// object oriented - bottom up approach 
// Real world entities have own properties and behaviours
// class -- blueprint from which an objects properties and behaviours are decides 

class Calculator // class name starts with capital letter
{
    // int a; -- we can also declare values
    public int add(int n1,int n2)
    {
        int r= n1+n2;
        return r;
    }
}

public class Object1 {
    public static void main(String[] args) {
        int num1=10;
        int num2= 20;
        Calculator calc =new Calculator(); // creating new cal object
        int res = calc.add(num1,num2); // calc.add(5,7)

        System.out.println("After adding:"+res);
        
    }
}
