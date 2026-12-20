import java.util.*;
class key {
    public static void search(int matrix[][],int key){
         for(int i=0;i<matrix.length;i++){
            for(int j=0; j<matrix[0].length;j++){
                if(matrix[i][j]==key){
                        System.out.print("found at(" + i +","+j+")");
                }
            }
         }
    }
    public static void main(String[] args) {
        int matrix[][]=new int[3][3];
        Scanner sc=new Scanner(System.in);
        int n=matrix.length,m=matrix[0].length;
        for(int i=0;i<n;i++){
            for(int j=0; j<m;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
         for(int i=0;i<n;i++){
            for(int j=0; j<m;j++){
                System.out.print(matrix[i][j] + " ");
                    }
            System.out.println();
         }
        search(matrix,9);
    }
}
//matrix.length for row and matrix[0].length is for column 
