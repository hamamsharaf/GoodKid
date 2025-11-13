import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        for (int test = 0; test < t; test++) {
            int n = scanner.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }


            int minIndex = 0;
            for (int i = 1; i < n; i++) {
                if (arr[i] < arr[minIndex]) {
                    minIndex = i;
                }
            }

            arr[minIndex]++;
            long product = 1;
            for (int i = 0; i < n; i++) {
                product *= arr[i];
            }

            System.out.println(product);
        }

        scanner.close();
    }
}