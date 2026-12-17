package DSA.Hashmaps.RansomFile_383;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Test {

 /*   Given two strings ransomNote and magazine, return true if ransomNote can be constructed using the letters from magazine,
    and false otherwise. Each letter in magazine can only be used once in ransomNote.

            Example 1: ransomNote = "a", magazine = "b" → false
    Example 2: ransomNote = "aa", magazine = "ab" → false
    Example 3: ransomNote = "aa", magazine = "aab" → true

            1 <= ransomNote.length, magazine.length <= 10^5
    Both strings consist of lowercase English letters.

  */
    
    String ransomNote;
    String magazine;

    public Test(String ransomNote ,  String magazine  ) {
        this.ransomNote = ransomNote;
        this.magazine = magazine;
    }


    public boolean Return(String ransomNote ,  String magazine) {



        if ( ransomNote.length() > magazine.length()) {

            return false;
        }
        LinkedHashMap< Character , Integer> myHashmap = new LinkedHashMap<>();

        for (int i = 0; i <  magazine.length(); i++) {

            char c  = magazine.charAt(i);
            myHashmap.put(c , myHashmap.getOrDefault(c ,0) + 1 );

        }

        for (int i = 0; i < ransomNote.length(); i++) {
            char tt  = ransomNote.charAt(i);
            /*
            The condition is longer than it needs to be. containsKey, != null and != 0 are all asking
            “do I have at least one of this letter left?”. If the key exists, its value is never null, so the null
check is redundant. getOrDefault(tt, 0) > 0 covers all thre
             */
         //   if (myHashmap.containsKey(tt) && myHashmap.get(tt) != null && myHashmap.get(tt) != 0) {

                if ( myHashmap.getOrDefault(tt , 0) > 0) {
                    int counter = myHashmap.get(tt);
                     myHashmap.put(tt, counter - 1);
                }else {
                return false;
            }
        }
        for ( Character x :myHashmap.keySet()) {

            System.out.println(x + " ," + myHashmap.get(x));
        }


        return true;
    }


}
