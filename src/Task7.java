import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    static void subsets(String[] arr, int i, String current) {
        calls++;

        if (i == arr.length) {
            System.out.println("{" + current + "}");
            return;
        }

        subsets(arr, i + 1, current);

        if (current.isEmpty()) {
            subsets(arr, i + 1, arr[i]);
        } else {
            subsets(arr, i + 1, current + "," + arr[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine().trim();

        String[] arr;

        if (input.isEmpty()) {
            arr = new String[0];
        } else {
            arr = input.split("\\s+");
        }

        subsets(arr, 0, "");

        System.out.println("Calls: " + calls);
    }
}