package DSA.LEETCODE;

public class CheckIfStringIsAPrefixOfArray {
     public boolean isPrefixString(String s, String[] words) {
        StringBuilder stringBuilder = new StringBuilder();

        for(String word : words){
            stringBuilder.append(word);

            if (stringBuilder.length() == s.length()){
                return stringBuilder.toString().equals(s);
            }
            if (stringBuilder.length() > s.length())
                return false;
        }
        return false;
    }
}
