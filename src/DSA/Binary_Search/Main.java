package DSA.Binary_Search;


/*Given an array of integers nums which is sorted in ascending order, and an integer target, write a function to search target in nums.
 If target exists, then return its index. Otherwise, return -1.

You must write an algorithm with O(log n) runtime complexity.*/


public class Main {

    public static int search(int[] arr, int target) {



        int low =0;

        int high = arr.length -1;


        int middle;

      while (low <= high ) {

           middle = low + (high - low) /2;

           System.out.println("The middle is + " +  middle);
            if (target == arr[middle]) {



                System.out.println( "he;lloooooooooo ");

                return middle;

            }

            if (target > arr[middle]) {
                low = middle +1;

            } else if (target < arr[middle]) {


                high = middle -1;

                }
            }

     //   while ( !middle < )
        System.out.println( " not here ");
        return -1;
    }





    public static void main(String[] args) {


        int arr[] = { 0,1,3,5,6,8};


        int n  = arr.length -1 ;

        int z =0;

      //  int middle = z + n / 2;

    //    search( arr , 8 , z , n);

  System.out.println(search( arr ,  6));



    }

}
