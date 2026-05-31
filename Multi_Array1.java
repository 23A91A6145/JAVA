        // Multi dimensional arrays 
// Arrys inside arrays are called multi d arrays 

public class Multi_Array1 {
    public static void main(String[] args) {
        int nums[][] = new int[3][4];

        for(int i=0;i<3;i++)
        {
            for (int j=0;j<4;j++)
            {
                System.out.print(nums[i][j] + " "); // print used to,prints output in same line
            }
            System.out.println(); // used to print output in next line (next itertaion)
        }
    }
}
