package DSA.Remove_Duplicates_from_Sorted_Array_26;


/*

Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.

Consider the number of unique elements in nums to be  to be K.
After removing duplicates, return the number of unique elements k.

The first k elements of nums should contain the unique numbers in sorted order.
The remaining elements beyond index k - 1 can be ignored.
 */


import java.util.Arrays;

public class Main {

    public  static int removeDuplicates(int[] nums) {

        int unique = 1;
        for (int fast = 1; fast < nums.length; fast++) {

            if (nums[fast] != nums[unique - 1]) {

                System.out.println( " sdsd" +  Arrays.toString(nums));
                nums[unique] = nums[fast];
                unique = unique +1;

            }

            System.out.println(Arrays.toString(nums));
        }return unique;

    }

    public static void main(String[] args) {

        int nums [] = { 0, 1, 2,2 , 3, 4,4 };

       System.out.println(removeDuplicates(nums));


    }
    }



