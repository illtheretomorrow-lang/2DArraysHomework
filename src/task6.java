import java.util.Scanner;
public class task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[6];
        int count = 0;
        System.out.print("Enter 6 scores: ");
        for (int i = 0; i < scores.length; i++){
            scores[i] = scanner.nextInt();
            if(scores[i] >= 60){
                count++;
            }
        }
        System.out.println("Passed: " + count);
    }
}
