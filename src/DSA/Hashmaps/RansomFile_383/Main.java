package DSA.Hashmaps.RansomFile_383;






/*


Given two strings ransomNote and magazine, return true if ransomNote can be constructed using the letters from magazine,
and false otherwise. Each letter in magazine can only be used once in ransomNote.

Example 1: ransomNote = "a", magazine = "b" → false
Example 2: ransomNote = "aa", magazine = "ab" → false
Example 3: ransomNote = "aa", magazine = "aab" → true

1 <= ransomNote.length, magazine.length <= 10^5
Both strings consist of lowercase English letters.

 */

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Main {


    public static void main(String[] args) {

        String ransomNote = "aa";
        String magazine = "aba";

 //    System.out.println(canConstruct(ransomNote ,  magazine));


        Test myTest  = new Test(ransomNote , magazine);


       System.out.println(myTest.Return(ransomNote , magazine ));







    }

}
