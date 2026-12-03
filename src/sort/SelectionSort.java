package sort;

public class SelectionSort {
    public static void sort(int[] data) {
        sortWithSteps(data);
    }

    public static Step[] sortWithSteps(int[] data) {
        if (data == null || data.length <= 1) {
            return new Step[0];
        }

        int n = data.length;
        Step[] steps = new Step[n - 1];

        for (int pass = 0; pass < n - 1; pass++) {
            int minIndex = pass;
            for (int j = pass + 1; j < n; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }

            int currentValue = data[pass];
            int minValue = data[minIndex];
            boolean swapped = minIndex != pass;
            if (swapped) {
                data[pass] = minValue;
                data[minIndex] = currentValue;
            }

            steps[pass] = new Step(
                    pass + 1,
                    pass,
                    minIndex,
                    currentValue,
                    minValue,
                    swapped,
                    copyArray(data));
        }

        return steps;
    }

    private static int[] copyArray(int[] data) {
        int[] copy = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            copy[i] = data[i];
        }
        return copy;
    }

    public static final class Step {
        public final int pass;
        public final int targetIndex;
        public final int minIndex;
        public final int targetValue;
        public final int minValue;
        public final boolean swapped;
        public final int[] state;

        private Step(
                int pass,
                int targetIndex,
                int minIndex,
                int targetValue,
                int minValue,
                boolean swapped,
                int[] state) {
            this.pass = pass;
            this.targetIndex = targetIndex;
            this.minIndex = minIndex;
            this.targetValue = targetValue;
            this.minValue = minValue;
            this.swapped = swapped;
            this.state = state;
        }
    }
}
