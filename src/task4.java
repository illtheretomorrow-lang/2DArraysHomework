import java.util.Scanner;
public class task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = {4, 63, 67, 81, 12, 8, 5};
        System.out.print("Enter limit: ");
        int limit = scanner.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > limit) {
                arr[i] = limit;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }}
