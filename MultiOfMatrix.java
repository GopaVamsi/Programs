package sfgefr;

import java.util.Scanner;

public class MultiOfMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of coloums you want for matrix 1");
		int row1 = sc.nextInt();
		System.out.println("Enter the no of rows you want for matrix 1");
		int col1 = sc.nextInt();
		System.out.println("Enter the no of coloums you want for matrix 2");
		int row2 = sc.nextInt();
		System.out.println("Enter the no of rows you want for matrix 2");
		int col2 = sc.nextInt();
		int[][] arr = new int[row1][col1];
		int[][] arr1 = new int[row2][col2];
		int[][] res =new int[row1][col2];
		if(row2 == col1) {
			
		System.out.println("Enter the elemnts for Second matrix 1");
		for(int i = 0; i < row1; i++) {
			
			for(int j = 0; j < col1; j++) {
				
				System.out.println("enter the element at postion ["+i+"] ["+j+"]");
				
				arr[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Enter the elemnts for Second matrix 2");
		for(int i = 0; i < row2; i++) {
			
			for(int j = 0; j < col2; j++) {
				
				System.out.println("enter the element at postion ["+i+"] ["+j+"]");
				arr1[i][j] = sc.nextInt();
				
			}
		}
		
		for(int i = 0; i < row1; i++) {
			for(int j = 0; j< col2;j++) {
				for(int k = 0;k < row2;k++) {
					res[i][j]+=arr[i][k] * arr1[k][j];
				}
			}
		}
		for(int i = 0; i < row1;i++) {
			for( int j = 0; j < col2; j++) {
				System.out.println("The Elements at res[" + i + "][" + j +"] = " + res[i][j]);
			}
		}
		}
		
		else {
			System.out.println("Matrix is not possible");
		}
	}

}
