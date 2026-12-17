import java.util.Scanner;

public class Task2 {
    public static int readArray(int n, int[] arr, int max, int i, Scanner sc, int[] calls){
        calls[0]++;
        if(i == n){
            return max;
        }
        arr[i] = sc.nextInt();
        if(arr[i] > max){
            max = arr[i];
        }
        return readArray(n, arr, max, i + 1, sc, calls);
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int max = Integer.MIN_VALUE;
        int[] calls = {0};

        System.out.println("Maximum value is: " + readArray(n, arr, max, 0, sc, calls));
    }
}
