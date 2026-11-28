import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
   Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 10 integers: ");
   int[] arr = new int[10];
   int count = 0;
   for (int i = 0; i < arr.length; i++){
       arr[i] = scanner.nextInt();
       if (arr[i] % 3 ==0 ){
           count++;
       }
   }
        System.out.println("Count: " + count);





    }
}
