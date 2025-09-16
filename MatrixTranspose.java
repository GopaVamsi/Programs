package DemoPrograms;

import java.util.Scanner;

public class MatrixTranspose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no of rows you want");
		int rows = sc.nextInt();
		System.out.println("Enter the no of coloums you want");
		int col = sc.nextInt();
		int[][] arr = new int[rows][col];
		int[][] res = new int [col][rows];
		for(int i = 0;i < rows; i++){
			for(int j = 0;j < col; j++){
				System.out.println("enter the element at [" + i + "] [" + j + "]");
				arr[i][j] = sc.nextInt();
			}
		}
		for(int i = 0; i < rows ; i++){
			for(int j = 0; j < col ; j++){
				
				res[j][i] = arr[i][j];
				
			}
		}
		System.out.println("Matrix before the transpose");
		for(int i = 0; i < rows; i++){
			for(int j = 0; j < col; j++){
				System.out.print(arr[i][j] + "   ");
			}
			System.out.println();
		}
		
		System.out.println("Matrix after the transpose");
		for(int i = 0; i < col; i++){
			for(int j = 0; j < rows; j++){
				System.out.print(res[i][j] + "   ");
			}
			System.out.println();
		}

	}

}
