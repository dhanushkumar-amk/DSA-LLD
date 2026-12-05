
package COLLEGE_PLACEMENT.LTM;

import java.util.HashMap;
import java.util.Map;

public class CharacterLength {

    public static void main(String[] args) {

        String s = "aaabbbcccdd";
        System.out.println(count(s));
    }

    private static String count(String s) {

        StringBuilder ans = new StringBuilder();

        HashMap<Character, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
        }

        for(Map.Entry<Character, Integer> set : hashMap.entrySet()){
            ans.append(set.getKey());
            ans.append(set.getValue());
        }

        return ans.toString();
    }
}
