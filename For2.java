    // Nested for loop 
// for working hrs of 5 days 

public class For2 {
    public static void main(String[] args) {
        // int i=1  -- we can use here or
        for (int i=1;i<=5;i++) // for (;i<=5;)
        {
            System.out.println("DAY " +i);
            for (int j=1;j<=8;j++)
            {
                System.out.println(" " +(j+8));
            }
        }
    }
}
