package search;

import java.util.List;

public class LinearSearch {
    public static int search(int[] data, int target) {
        return search(data, target, null);
    }

    public static int search(int[] data, int target, List<Step> steps) {
        if (data == null || data.length == 0) {
            return -1;
        }

        for (int i = 0; i < data.length; i++) {
            int value = data[i];
            boolean matched = value == target;
            if (steps != null) {
                steps.add(new Step(i, value, matched));
            }
            if (matched) {
                return i;
            }
        }

        return -1;
    }

    public static final class Step {
        public final int index;
        public final int value;
        public final boolean matched;

        private Step(int index, int value, boolean matched) {
            this.index = index;
            this.value = value;
            this.matched = matched;
        }
    }
}
