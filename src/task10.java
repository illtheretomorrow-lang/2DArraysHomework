public class task10 {
    public static void main(String[] args){
        int[][] arr = {
                {3, 45, 6, 8},
                {9, 81, 5, 7},
                {67, 9, 8, 4}
        };
        for (int i = 0; i < arr.length; i++){
            int max = arr[i][0];
            for (int j = 1; j < arr[i].length; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
            System.out.println("Maximum: " + max);
        }










    }
}
