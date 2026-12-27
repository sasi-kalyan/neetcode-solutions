import java.util.Arrays;

public class ValidAnagram {

    /*
        approach-1: convert the strings to char array, sort and check equality.
     */
    public static boolean isAnagram_1(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char[] sarr = s.toCharArray();
        char[] tarr = t.toCharArray();

        Arrays.sort(sarr);
        Arrays.sort(tarr);

        return Arrays.equals(sarr, tarr);
    }

    /*
        approach-2: traversing the one string [s] char by char, and replace the other string [t] indexes with "" (empty), eventually
        we can check that the other string is completely empty and length is zero.
     */
    public static boolean isAnagram_2(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        StringBuilder sb = new StringBuilder(t);
        for(int i = 0; i < s.length(); i++){
            int ind = sb.indexOf(String.valueOf(s.charAt(i)));
            if(ind == - 1){
                return false;
            }

            sb.replace(ind, ind + 1, "");
        }

        return sb.length() == 0;
    }

    /*
        approach-3: using frequency of elements
     */
    public static boolean isAnagram_3(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for(int c : freq){
            if(c != 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(isAnagram_1("carrace", "racecar"));
        System.out.println(isAnagram_2("jam", "jar"));
        System.out.println(isAnagram_3("mon", "nom"));
    }
}
