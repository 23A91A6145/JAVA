        // Method_overloading 
// It can have same method name but different parameters(int,double,size etc)

class Calculator
{
    public int add(int a,int b)
    {
        return a+b;
    }
    public int add(int a,int b,int c)
    {
        return a+b+c;
    }
    public double add(double a,int b)
    {
        return a+b;
    }
}


public class Method_overloading1 {
    public static void main(String[] args) {
        Calculator obj =new Calculator();
        int res= obj.add(3,4);
        System.out.println(res);
    }
    
}
