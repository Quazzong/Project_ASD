package interfaces;

import java.util.List;

@FunctionalInterface
public interface SortAlgorithm<S> {
    void sort(int[] data, List<S> steps);

    default void sort(int[] data) {
        sort(data, null);
    }
}
