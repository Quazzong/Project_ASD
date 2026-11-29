package search;

import java.util.List;

public class BinarySearch {
    public static int search(int[] data, int target) {
        return search(data, target, null);
    }

    public static int search(int[] data, int target, List<Step> steps) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int value = data[mid];
            if (steps != null) {
                steps.add(new Step(low, high, mid, value));
            }

            if (value < target) {
                low = mid + 1;
            } else if (value > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }

        return -1;
    }

    public static final class Step {
        public final int left;
        public final int right;
        public final int middle;
        public final int value;

        private Step(int left, int right, int middle, int value) {
            this.left = left;
            this.right = right;
            this.middle = middle;
            this.value = value;
        }
    }
}
