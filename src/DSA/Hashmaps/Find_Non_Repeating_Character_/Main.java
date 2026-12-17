package DSA.Hashmaps.Find_Non_Repeating_Character_;


// Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

//

import java.util.HashMap;
public class Main {

    public static void main(String[] args) {

        HashMap<Character, Integer> myHashmap = new HashMap<>();
        String s = "leetcod";
        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (myHashmap. containsKey(c)) {

                myHashmap.put(s.charAt(i), myHashmap.get(c) + 1);

            } else {

                myHashmap.put(s.charAt(i), 1);

            }
            //     myHashmap.put( i, s.charAt(i) );
            //     myHashmap.put( 1 , myHashmap.getOrDefault())
            //     if (myHashmap.get()

        }

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (myHashmap.get(c) == 1) {
          //      System.out.println(i);

                System.out.println( "hello");

            }else {
                System.out.println( " - 1");
            }


            //   if (myHashmap.containsValue() myHashmap.containsValue())


        }

    /*    for ( char x: myHashmap.keySet()) {

            System.out.println(myHashmap.get(x));

        }*/

    }
}