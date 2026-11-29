package interfaces;

import java.util.List;

@FunctionalInterface
public interface SearchAlgorithm<S> {
    int search(int[] data, int target, List<S> steps);

    default int search(int[] data, int target) {
        return search(data, target, null);
    }
}
