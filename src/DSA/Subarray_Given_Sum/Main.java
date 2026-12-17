package DSA.Subarray_Given_Sum;

import java.util.*;


public class Main {

/*

x`
If there is more than one subarray with the sum of the given number, print any of them.



It uses the algebra prefix sum which

*/
    public static void main(String[] args) {

        System.out.println("Hello");

        int arr [] ={ 15, 6, 3,9, 5, 1,7};

        int n = arr.length;
        int sum = 12 ;
        int curr_sum = 0;
        int foundIndex;


        int end= 0;
        int start  = 0;

        HashMap<Integer , Integer> newHashmap = new HashMap<>();

        for (int i = 0; i <n ; i++) {

            curr_sum = curr_sum + arr[i];
            newHashmap.put(curr_sum , i);

            if ( newHashmap.containsKey(curr_sum -  sum )) {

                start = newHashmap.get(curr_sum - sum) + 1;
                end = i;

         //       System.out.println(newHashmap.get(sum));

            }



        }

        System.out.println( " The sum  is found between  " + start +  " " + end);
/*

        for ( Integer x : newHashmap.values()) {

         //   System.out.println(x);

            System.out.println(newHashmap.keySet());

        }
*/


        
/*

        for (int i = 0; i < n ; i++) {
            curr_sum = 0;
            System.out.println(" -------------");
            for (int j = i; j < n ; j++) {

                if (arr[j] ==sum ) {
                    System.out.println(j);
                    break;
                }
                curr_sum = curr_sum + arr[j];

                if (curr_sum == sum) {


                    System.out.println( " The Sum is found in this sub array " + i + " "+ j );

                    break;

                }

                System.out.println(curr_sum);
            }
            }

*/


// System.out.println(arr[i]);









    }





}

