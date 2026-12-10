
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store numbers and their indexes
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Apply operations
        for (int[] op : operations) {
            int old = op[0];
            int ne = op[1];

            int index = map.get(old);

            nums[index] = ne;

            map.remove(old);
            map.put(ne, index);
        }

        return nums;
    }
}
