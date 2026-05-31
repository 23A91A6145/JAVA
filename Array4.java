        // Array methods 
// like sort,tostring,equals etc
// importing arrays functions

import java.util.Arrays;

public class Array4 {
    public static void main(String[] args) {
        int[] nums = {5, 3, 6, 1, 2};
        int[] nums1 = {7, 3, 5, 2};

        // sort modifies the array (returns void)
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums)); 

        // check equality (will be false because lengths/values differ)
        System.out.println(Arrays.equals(nums, nums1));

        int[] arr = new int[5];
        // fill assigns value to every element (returns void)
        Arrays.fill(arr, 7);
        System.out.println(Arrays.toString(arr)); // print filled array
    }
}
