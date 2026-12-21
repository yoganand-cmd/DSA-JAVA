//Question 3 : Write a program to Find Transpose of a Matrix.
//What is Transpose?
//Transpose of a matrix is the process of swapping the rows to columns
import java.util.*;
class transposequestion{
    public static void main(String[] args) {
        int[][] nums={{1,4,9},{11,4,3},{2,2,3}};
        int row=3,col=3;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums[0].length;j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
        int [][] transpose=new int[col][row];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                transpose[j][i]=nums[i][j];
            }
        }
        for(int i = 0; i < col; i++) {
            for(int j = 0; j < row; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
