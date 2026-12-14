
import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

public class AlgorithmAnalysis {

    private static int[] generateArray(int size) {
        Random random = new Random(42);
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100000);
        }

        return array;
    }

    private static void measure(String name, int[] original,
                                Consumer<int[]> algorithm) {

        int[] array = original.clone();

        long start = System.nanoTime();

        algorithm.accept(array);

        long end = System.nanoTime();

        double milliseconds = (end - start) / 1_000_000.0;

        System.out.printf("%-18s %10.3f ms%n",
                name, milliseconds);
    }

    public static void demo() {
        System.out.println("\n--- Algorithm Analysis ---");

        int[] sizes = {1000, 5000, 10000};

        for (int size : sizes) {
            int[] array = generateArray(size);

            System.out.println("\nArray size: " + size);

            measure("Bubble Sort", array,
                    SortingAlgorithms::bubbleSort);

            measure("Insertion Sort", array,
                    SortingAlgorithms::insertionSort);

            measure("Merge Sort", array,
                    SortingAlgorithms::mergeSort);
        }
    }
}
