public class Main {

    public static int findPeakElement(int[] nums) {

        int low = 0;
        int high = nums.length - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[mid + 1]) {
                // Peak is on the left side
                high = mid;
            } 
            else {
                // Peak is on the right side
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 1};

        int index = findPeakElement(nums);

        System.out.println("Peak element: " + nums[index]);
        System.out.println("Peak index: " + index);
    }
}