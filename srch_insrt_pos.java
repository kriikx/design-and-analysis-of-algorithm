import java.util.*;

public class srch_insrt_pos {
    public static void main(String[] args) {

        int[] nums = {1, 3, 5, 6};
        int target = 5;

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                System.out.println("Position: " + mid);
                return;
            }
            else if (nums[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        System.out.println("Position: " + low);
    }
}