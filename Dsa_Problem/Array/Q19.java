
// Q19. Write a Java program to add two matrices of the same size.

import java.util.Scanner;
public class Q19{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of rows : ");
        int r = sc.nextInt();
        System.out.print("Enter the no. of col. : ");
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] sum = new int[r][c];

        // taking input of 1st matrix
        System.out.println("Element of 1st matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print((i+1) + " row "+(j+1) +" element : ");
                a[i][j] = sc.nextInt();
            }
        }

        // taking input of 2nd matrix: 
        System.out.println();

        System.out.println("Element of 2nd matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print((i+1) +  " row "+ (j+1) +" element : ");
                b[i][j] = sc.nextInt();
            }
        }

        System.out.println();

        
        for(int i=0;i<r;i++){
            for(int j =0;j<c;j++){
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        // print 1st matrix
        System.out.println("1st matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(a[i][j] + "  ");
            }
            System.out.println();
        }

        System.out.println("2st matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(b[i][j] + "  ");
            }
            System.out.println();
        }

        // printing sum of matrix:
        System.out.println("Sum of two matrix is : ");
        for(int i=0;i<r;i++){
            for(int j =0;j<c;j++){
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

    }
}














/*

=================================Remember it====================================
🔑 Key Points to Remember – Matrix Addition

Same Size Condition

Both matrices must have same number of rows and columns.

Use 2-D Arrays

Matrices are stored using two-dimensional arrays in Java.

Three Matrices Required

First matrix

Second matrix

Result (sum) matrix

Nested Loops are Mandatory

Outer loop → rows

Inner loop → columns
*/