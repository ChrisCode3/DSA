package DSA.Two_Pointer;

public class Main {

    // the way to solve 2 pointer is to find if in a array there is the target number
    // if tyhe array is sorted we c can do this methode
    // to create a pointer ie a marker at the start of the array and at the end
    // the array will be sorted
    // if the number that you looking for is bigger that you found that you must move the pointer to the right (a++)
    // if the nuumber that you have looking for is smaller that you must move the pointer to the left (n--)
    // 2 pointer is solved in O(n)
    //  the same ph




    static boolean twoPointer(int arr[], int target) {

        int a = 0;
        int n = arr.length - 1;
        int testTotal;

        for (int i = 0; i < arr.length; i++) {

            testTotal = arr[a] + arr[n];
            if (testTotal == target) {
                System.out.println(testTotal);
                return true;
            }
            if (testTotal < target) {
                a++;
            } else {
                n--;}
        }
        return false;
    }
    public static void main(String[] args) {


    int x [] = { 2 ,3, 5,6  }                   ;

        int arr[] = {1, 2, 5, 8, 11, 16};
        int target = 15;
        System.out.println(twoPointer(arr , target));
        String me = "sds";
        int len = me.length();

        for (int i = 0; i < len; i++) {
            System.out.println(me.charAt(i));
        }
    }
}



