import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import interfaces.SearchAlgorithm;
import interfaces.SortAlgorithm;
import search.BinarySearch;
import search.LinearSearch;
import sort.BubbleSort;
import sort.SelectionSort;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("========================================");
            System.out.println("   PROGRAM SORTING & SEARCHING (ASD)");
            System.out.println("========================================");
            System.out.println();
            System.out.println("--- Mode Input Data ---");
            System.out.println("1. Input acak");
            System.out.println("2. Input manual");
            Integer mode = readInt(input, "Pilih mode input: ", 1, 2);
            if (mode == null) {
                return;
            }

            int[] data;
            System.out.println();
            if (mode == 1) {
                Integer count = readInt(input, "Jumlah angka (minimal 1): ", 1, Integer.MAX_VALUE);
                if (count == null) {
                    return;
                }
                data = generateRandomData(count);
            } else {
                data = readManualData(input);
            }

            System.out.println();
            System.out.println("Data awal: " + arrayToString(data));
            if (data.length == 0) {
                System.out.println("Belum ada angka untuk dicari.");
                return;
            }
            System.out.println();
            System.out.println("--- Pilih Proses ---");
            System.out.println("1. Sort lalu search");
            System.out.println("2. Langsung search");
            Integer process = readInt(input, "Pilih proses: ", 1, 2);
            if (process == null) {
                return;
            }
            if (process == 1) {
                if (!runSortMenu(input, data)) {
                    return;
                }
            }
            runSearchMenu(input, data);
        }
    }

    // Kalau nambah metode sort, masukin pilihannya di menu ini.
    private static boolean runSortMenu(Scanner input, int[] data) {
        System.out.println();
        System.out.println("--- Metode Pengurutan ---");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("0. Keluar");
        Integer method = readInt(input, "Pilih metode pengurutan: ", 0, 2);
        if (method == null || method == 0) {
            return false;
        }

        if (method == 1) {
            runBubbleSort(data);
        } else {
            runSelectionSort(data);
        }
        System.out.println();
        System.out.println("Data setelah sort: " + arrayToString(data));
        return true;
    }

    // BubbleSort.java nyatet langkahnya, ini untuk nampilin hasil tiap langkah.
    private static void runBubbleSort(int[] data) {
        List<BubbleSort.Step> steps = new ArrayList<>();
        SortAlgorithm<BubbleSort.Step> algorithm = BubbleSort::sort;
        algorithm.sort(data, steps);
        printBubbleSortSteps(steps, data.length);
    }

    private static void printBubbleSortSteps(List<BubbleSort.Step> steps, int length) {
        System.out.printf("%nBubble Sort | jumlah elemen=%d%n", length);
        if (steps.isEmpty()) {
            System.out.println("Tidak ada langkah pertukaran yang diperlukan.");
            return;
        }

        int stepWidth = String.valueOf(steps.size()).length();
        int idxWidth = String.valueOf(Math.max(0, length - 1)).length();
        int valWidth = 1;
        for (BubbleSort.Step step : steps) {
            valWidth = Math.max(valWidth, String.valueOf(step.leftValue).length());
            valWidth = Math.max(valWidth, String.valueOf(step.rightValue).length());
        }

        String rowFormat = "%" + stepWidth + "d. indeks %" + idxWidth + "d (%" + valWidth
                + "d) vs %" + idxWidth + "d (%" + valWidth + "d) -> %-5s | %s%n";
        int currentPass = -1;
        for (int i = 0; i < steps.size(); i++) {
            BubbleSort.Step step = steps.get(i);
            if (step.pass != currentPass) {
                currentPass = step.pass;
                System.out.printf("Pass %d:%n", currentPass);
            }
            String action = step.swapped ? "tukar" : "tetap";
            System.out.printf(rowFormat,
                    i + 1,
                    step.leftIndex,
                    step.leftValue,
                    step.rightIndex,
                    step.rightValue,
                    action,
                    arrayToString(step.state));
        }
    }

    // SelectionSort.java nyatet langkahnya pakai array, ini untuk nampilin hasil tiap langkah.
    private static void runSelectionSort(int[] data) {
        SelectionSort.Step[] steps = SelectionSort.sortWithSteps(data);
        System.out.printf("%nSelection Sort | jumlah elemen=%d%n", data.length);
        if (steps.length == 0) {
            System.out.println("Tidak ada langkah pertukaran yang diperlukan.");
            return;
        }
        for (SelectionSort.Step step : steps) {
            String action = step.swapped ? "tukar" : "tetap";
            System.out.printf("Pass %d: indeks %d (%d) <-> min indeks %d (%d) -> %-5s | %s%n",
                    step.pass, step.targetIndex, step.targetValue,
                    step.minIndex, step.minValue, action, arrayToString(step.state));
        }
    }

    // Kalau nambah metode search, masukin pilihannya di menu ini.
    private static void runSearchMenu(Scanner input, int[] data) {
        System.out.println();
        Integer target = readInt(input, "Angka yang dicari: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (target == null) {
            return;
        }

        boolean sorted = isSortedAscending(data);
        int index;
        while (true) {
            System.out.println();
            System.out.println("--- Metode Pencarian ---");
            System.out.println("1. Binary Search" + (sorted ? "" : " (memerlukan data terurut)"));
            System.out.println("2. Linear Search");
            System.out.println("0. Keluar");
            Integer method = readInt(input, "Pilih metode pencarian: ", 0, 2);
            if (method == null || method == 0) {
                return;
            }

            if (method == 1) {
                if (!sorted) {
                    System.out.println("Binary Search memerlukan data terurut menaik. Silakan pilih Linear Search.");
                    continue;
                }
                index = runBinarySearch(data, target);
                break;
            }

            index = runLinearSearch(data, target);
            break;
        }

        System.out.println();
        if (index == -1) {
            System.out.printf("Hasil: %d tidak ditemukan.%n", target);
        } else {
            System.out.printf("Hasil: %d ditemukan di indeks %d.%n", target, index);
        }
    }

    // BinarySearch.java nyatet langkahnya, ini untuk nampilin hasil tiap langkah.
    private static int runBinarySearch(int[] data, int target) {
        List<BinarySearch.Step> steps = new ArrayList<>();
        SearchAlgorithm<BinarySearch.Step> algorithm = BinarySearch::search;
        int index = algorithm.search(data, target, steps);
        printBinarySearchSteps(steps, target);
        return index;
    }

    private static void printBinarySearchSteps(List<BinarySearch.Step> steps, int target) {
        System.out.printf("%nBinary Search | target=%d | indeks berbasis 0%n", target);
        if (steps.isEmpty()) {
            return;
        }

        int stepWidth = String.valueOf(steps.size()).length();
        int idxWidth = 1;
        int valWidth = 1;
        for (BinarySearch.Step step : steps) {
            idxWidth = Math.max(idxWidth, String.valueOf(step.right).length());
            valWidth = Math.max(valWidth, String.valueOf(step.value).length());
        }

        String prefixFormat = "%" + stepWidth + "d. low=%" + idxWidth + "d high=%" + idxWidth
                + "d mid=%" + idxWidth + "d | %" + valWidth + "d ";
        for (int i = 0; i < steps.size(); i++) {
            BinarySearch.Step step = steps.get(i);
            System.out.printf(prefixFormat, i + 1, step.left, step.right, step.middle, step.value);
            if (step.value == target) {
                System.out.printf("== %d -> stop%n", target);
            } else if (step.value < target) {
                System.out.printf("<  %d -> low=%d%n", target, step.middle + 1);
            } else {
                System.out.printf(">  %d -> high=%d%n", target, step.middle - 1);
            }
        }
    }

    // LinearSearch.java nyatet langkahnya, ini untuk nampilin hasil tiap langkah.
    private static int runLinearSearch(int[] data, int target) {
        List<LinearSearch.Step> steps = new ArrayList<>();
        SearchAlgorithm<LinearSearch.Step> algorithm = LinearSearch::search;
        int index = algorithm.search(data, target, steps);
        printLinearSearchSteps(steps, target);
        return index;
    }

    private static void printLinearSearchSteps(List<LinearSearch.Step> steps, int target) {
        System.out.printf("%nLinear Search | target=%d | indeks berbasis 0%n", target);
        if (steps.isEmpty()) {
            return;
        }

        int stepWidth = String.valueOf(steps.size()).length();
        int idxWidth = String.valueOf(steps.get(steps.size() - 1).index).length();
        int valWidth = 1;
        for (LinearSearch.Step step : steps) {
            valWidth = Math.max(valWidth, String.valueOf(step.value).length());
        }

        String rowFormat = "%" + stepWidth + "d. indeks=%" + idxWidth + "d | %" + valWidth
                + "d %s %d -> %s%n";
        for (int i = 0; i < steps.size(); i++) {
            LinearSearch.Step step = steps.get(i);
            String operator = step.matched ? "==" : "!=";
            String status = step.matched ? "ditemukan, stop" : "lanjut";
            System.out.printf(rowFormat, i + 1, step.index, step.value, operator, target, status);
        }
    }

    // Supaya ga duplikat.
    private static int[] generateRandomData(int count) {
        int[] data = new int[count];
        int[] candidates = new int[count + 1];
        for (int i = 0; i < candidates.length; i++) {
            candidates[i] = i;
        }

        int remaining = candidates.length;
        for (int i = 0; i < data.length; i++) {
            int index = (int) (Math.random() * remaining);
            data[i] = candidates[index];
            candidates[index] = candidates[remaining - 1];
            remaining--;
        }
        return data;
    }

    // Simpan angka sesuai urutan input. Kalau ada yang sama, lewati.
    private static int[] readManualData(Scanner input) {
        List<Integer> numbers = new ArrayList<>();
        System.out.println("Masukkan angka satu per satu. Ketik selesai untuk berhenti.");
        while (input.hasNext()) {
            if (input.hasNextInt()) {
                int value = input.nextInt();
                boolean duplicate = false;
                for (int number : numbers) {
                    if (number == value) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) {
                    System.out.printf("%d sudah ada. Masukkan angka lain atau ketik selesai.%n", value);
                } else {
                    numbers.add(value);
                }
                continue;
            }

            String command = input.next();
            if (command.equalsIgnoreCase("selesai")) {
                break;
            }
            System.out.println("Masukkan bilangan bulat atau ketik selesai.");
        }

        int[] data = new int[numbers.size()];
        for (int i = 0; i < data.length; i++) {
            data[i] = numbers.get(i);
        }
        return data;
    }

    private static Integer readInt(Scanner input, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                return null;
            }
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Masukkan bilangan bulat yang valid.");
        }
    }

    private static boolean isSortedAscending(int[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i] < data[i - 1]) {
                return false;
            }
        }
        return true;
    }

    private static String arrayToString(int[] data) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(data[i]);
        }
        return sb.append("]").toString();
    }
}
