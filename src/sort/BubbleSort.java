package sort;

import java.util.Arrays;
import java.util.List;

public class BubbleSort {
    public static void sort(int[] data) {
        sort(data, null);
    }

    public static void sort(int[] data, List<Step> steps) {
        if (data == null || data.length <= 1) {
            return;
        }

        int n = data.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - pass; j++) {
                int leftValue = data[j];
                int rightValue = data[j + 1];
                boolean shouldSwap = leftValue > rightValue;
                if (shouldSwap) {
                    data[j] = rightValue;
                    data[j + 1] = leftValue;
                    swapped = true;
                }
                if (steps != null) {
                    steps.add(new Step(pass + 1, j, j + 1, leftValue, rightValue, shouldSwap, Arrays.copyOf(data, n)));
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static final class Step {
        public final int pass;
        public final int leftIndex;
        public final int rightIndex;
        public final int leftValue;
        public final int rightValue;
        public final boolean swapped;
        public final int[] state;

        private Step(
                int pass,
                int leftIndex,
                int rightIndex,
                int leftValue,
                int rightValue,
                boolean swapped,
                int[] state) {
            this.pass = pass;
            this.leftIndex = leftIndex;
            this.rightIndex = rightIndex;
            this.leftValue = leftValue;
            this.rightValue = rightValue;
            this.swapped = swapped;
            this.state = state;
        }
    }
}
