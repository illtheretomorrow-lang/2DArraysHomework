public class task9 {
    public static void main (String[] args){
int[][] arr = {
        {23, 45, 5},
        {67, -34, 6},
        {1, 34, 67}
};
for (int i = 0; i < arr.length; i++){
    int sum = 0;
    for (int j = 0; j < arr[i].length; j++){
        sum += arr[i][j];
    }
    System.out.println("Sum: " + sum);
}







    }
}
