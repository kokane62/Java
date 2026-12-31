package MultiDimensionalArrayy;

public class LargeElement {
    public static void main(String[] args) {
        int[][] arr= {
            {10,20,30},
            {400,50,60},
            {70,80,90}
        };
        int max= arr[0][0];
        for(int i =0;i<arr.length;i++){
            for(int j =0;j<arr[i].length;j++){
                if (arr[i][j] > max ){
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest element from an array:"+ max);
    }
    
}
