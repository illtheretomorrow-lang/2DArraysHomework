public class task8 {
    public static void main(String[] args){
int[] arr1 = {4, 67, 34, 1, 12, 9};
int[] arr2 = {45, 19, 6, 1, 3, 67};
int count = 0;
for (int i = 0; i < arr1.length; i++){
    if(arr1[i] == arr2[i]){
        count++;
    }
}
        System.out.println("Matches: " + count);








    }
}
