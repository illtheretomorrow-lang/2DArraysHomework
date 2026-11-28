import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
Scanner scanner = new Scanner (System.in);
int[] arr = {5, 67, 23, 1, 23, 7, 67, 4};
        System.out.print("Enter value: ");
int value = scanner.nextInt();
int index = -1;
for (int i = 0 ; i < arr.length; i++){
    if (arr[i] == value){
        index = i;
        break;
    }
}
if(index != -1){
    System.out.println("Index: " + index);
}
else{
    System.out.println("not found. ");
}










    }
}
