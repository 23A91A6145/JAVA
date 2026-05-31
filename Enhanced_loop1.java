    //Enhanced for loop 
// To print values in matrix form

public class Enhanced_loop1 {
    public static void main(String[] args) {
        int nums[][] = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                nums[i][j] = (int)(Math.random() * 10); // Random numbers 0-9
            }
        }
               // enhanced for loop
        // inner array: array  -- (int n[]:nums)
        for (int[] n : nums) {            // For each row in nums
            for (int m : n) {             // For each element in row
                System.out.print(m + " ");
            }
            System.out.println();         
        }
    }
}