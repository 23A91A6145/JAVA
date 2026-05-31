        // Arthemetic operators 
// like add,sub,mul,div,remainder etc 

public class Arthemetic_operators1{
    public static void main(String[] args) {
        int a=7;
        int b=5;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);

        // a=a+1 or a+=1 or a++ or res= ++a -- are same. [but not same res=a++]
        // a++ - post imcrement , a-- pre - increment 

        // res=a++ -- first fetch then increment value [output is 7]
        // res = ++a -- first increment then fetch value [output is 8]

    }
}