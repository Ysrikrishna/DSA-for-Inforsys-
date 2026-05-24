package BacktrackingAndRecursion;
import java.util.*;

public class PowerSet {
    static List<List<Integer>> ans = new ArrayList<>();

    public static void findSubsets(int[] nums, int index, List<Integer> current) {

        // Base Case
        if(index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Include current element
        current.add(nums[index]);
        findSubsets(nums, index + 1, current);

        // Backtrack
        current.remove(current.size() - 1);

        // Exclude current element
        findSubsets(nums, index + 1, current);
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        findSubsets(nums, 0, new ArrayList<>());

        System.out.println(ans);
    }
}
