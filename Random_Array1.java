    // random values
// storing random values performing operations

public class Random_Array1 {
    public static void main(String[] args) {
        int nums[][] = new int[3][4];

        // Fill array with random numbers
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                nums[i][j] = (int)(Math.random() * 100);  // casting from double random to int
            }
        }

        for(int i=0;i<3;i++)
        {
            for (int j=0;j<4;j++)
            {
                System.out.print(nums[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}