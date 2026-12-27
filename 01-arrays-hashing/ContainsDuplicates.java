import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ContainsDuplicates {

    /*
        approach-1: maintain seen (set) that holds already visited elements, if current element
        already exists in visited proves it contains duplicates. hence, return true else false.
     */
    public boolean containsDuplicate_1(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for(int i : nums){

            if(seen.contains(i)){
                return true;
            }else{
                seen.add(i);
            }
        }

        return false;
    }

    /*
        approach-2: using java streams!!
     */
    public boolean containsDuplicate_2(int[] nums) {

        Set<Integer> set = Arrays.stream(nums)
                .mapToObj(Integer::valueOf)
                .collect(Collectors.toSet());

        if(set.size() != nums.length){
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,3,1};
    }
}
