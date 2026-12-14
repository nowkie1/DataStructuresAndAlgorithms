
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> AlgorithmAnalysis.demo();
                case 2 -> SortingAlgorithms.demo();
                case 3 -> {
                    BinarySearchTree.demo();
                    MinHeap.demo();
                }
                case 4 -> Recursion.demo();
                case 5 -> SpamDetector.demo();
                case 6 -> BasicDataStructures.demo();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== DATA STRUCTURES & ALGORITHMS =====");
        System.out.println("1. Algorithm Analysis");
        System.out.println("2. Sorting Algorithms");
        System.out.println("3. Trees and Heaps");
        System.out.println("4. Recursion");
        System.out.println("5. Spam Detection");
        System.out.println("6. Basic Data Structures");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }
}
