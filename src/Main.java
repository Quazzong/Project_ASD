import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import interfaces.SearchAlgorithm;
import interfaces.SortAlgorithm;
import search.BinarySearch;
import sort.BubbleSort;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1. Input acak");
            System.out.println("2. Input manual");
            Integer mode = readInt(input, "Pilih mode input: ", 1, 2);
            if (mode == null) {
                return;
            }

            int[] data;
            if (mode == 1) {
                Integer count = readInt(input, "Jumlah angka (minimal 1): ", 1, Integer.MAX_VALUE);
                if (count == null) {
                    return;
                }
                data = generateRandomData(count);
            } else {
                data = readManualData(input);
            }

            System.out.println("Data awal: " + Arrays.toString(data));
            if (data.length == 0) {
                System.out.println("Belum ada angka untuk dicari.");
                return;
            }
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
        System.out.println("1. Bubble Sort");
        System.out.println("0. Keluar");
        Integer method = readInt(input, "Pilih metode pengurutan: ", 0, 1);
        if (method == null || method == 0) {
            return false;
        }

        runBubbleSort(data);
        System.out.println("Data setelah sort: " + Arrays.toString(data));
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
        int currentPass = -1;
        for (int i = 0; i < steps.size(); i++) {
            BubbleSort.Step step = steps.get(i);
            if (step.pass != currentPass) {
                currentPass = step.pass;
                System.out.printf("Pass %d:%n", currentPass);
            }
            String action = step.swapped ? "tukar" : "tetap";
            System.out.printf("%d. indeks %d (%d) vs %d (%d) -> %s | %s%n",
                    i + 1,
                    step.leftIndex,
                    step.leftValue,
                    step.rightIndex,
                    step.rightValue,
                    action,
                    Arrays.toString(step.state));
        }
    }

    // Kalau nambah metode search, masukin pilihannya di menu ini.
    private static void runSearchMenu(Scanner input, int[] data) {
        if (!isSortedAscending(data)) {
            System.out.println("Pencarian belum tersedia untuk data ini. Binary Search memerlukan data terurut menaik.");
            return;
        }

        Integer target = readInt(input, "Angka yang dicari: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (target == null) {
            return;
        }
        System.out.println("1. Binary Search");
        System.out.println("0. Keluar");
        Integer method = readInt(input, "Pilih metode pencarian: ", 0, 1);
        if (method == null || method == 0) {
            return;
        }

        int index = runBinarySearch(data, target);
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
        for (int i = 0; i < steps.size(); i++) {
            BinarySearch.Step step = steps.get(i);
            System.out.printf("%d. low=%d high=%d mid=%d | ", i + 1, step.left, step.right, step.middle);
            if (step.value == target) {
                System.out.printf("%d = %d -> stop%n", step.value, target);
            } else if (step.value < target) {
                System.out.printf("%d < %d -> low=%d%n", step.value, target, step.middle + 1);
            } else {
                System.out.printf("%d > %d -> high=%d%n", step.value, target, step.middle - 1);
            }
        }
    }

    // Supaya ga duplikat.
    private static int[] generateRandomData(int count) {
        int[] data = new int[count];
        int[] candidates = new int[count + 1];
        for (int i = 0; i < candidates.length; i++) {
            candidates[i] = i;
        }

        Random random = new Random();
        int remaining = candidates.length;
        for (int i = 0; i < data.length; i++) {
            int index = random.nextInt(remaining);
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
}
