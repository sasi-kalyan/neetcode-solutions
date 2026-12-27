import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    /*
        brute-force: iterate the elements repeatedly until the target element found,

        time-complexity: O(n^2)
        space-complexity: O(1) i.e constant
     */
    public static int[] twoSum_1(int[] arr, int target) {
        for(int i=0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){

                if(arr[i] + arr[j] == target){
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }


    /*
        approach-2: Two Sum problem using a HashMap in O(n) average time.

        time-complexity: O(n^2)
        space-complexity: O(n) i.e since we are using hashmap
     */
    public static int[] twoSum_2(int[] arr, int target){

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++){
            if(map.containsKey(arr[i])){
                return new int[]{i, map.get(arr[i])};
            }else{
                int complement = target - arr[i];
                map.put(complement, i);
            }
        }

        return new int[]{-1,-1};
    }

    public static void main(String[] args) {

        int[] res = twoSum_2(new int[]{3,4,5,6}, 7);
        Arrays.stream(res).forEach(System.out::println);
    }
}
