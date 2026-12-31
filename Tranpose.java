package MultiDimensionalArrayy;

public class Tranpose {
    public static void main(String[] args){
        int[][] arr = {
            {10,20,30},
            {40,50,60},
            {70,80,90}
        };
        int rows= arr.length;
        int cols= arr[0].length;
        int[][] tranpose= new int[cols][rows];
        for (int i=0;i<rows;i++){
            for (int j=0;j<cols;j++){
                tranpose[j][i]=arr[i][j];
            }
        }
        for(int i=0;i<cols;i++){
            for (int j=0;j<rows;j++){
                System.out.print(tranpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
