package sfgefr;

import java.util.Scanner;

public class SubtractionOfMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of coloums you want");
		int m = sc.nextInt();
		System.out.println("Enter the no of rows you want");
		int n = sc.nextInt();
		int[][] arr = new int[m][n];
		int[][] arr1 = new int[m][n];
		int[][] res =new int[m][n];
		System.out.println("Enter the elemnts for Second matrix 1");
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				System.out.println("enter the element at postion ["+i+"] ["+j+"]");
				arr[i][j] = sc.nextInt();
			}
		}
		System.out.println("Enter the elemnts for Second matrix 2");
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				System.out.println("enter the element at postion ["+i+"] ["+j+"]");
				arr1[i][j] = sc.nextInt();
			}
		}
		for(int i = 0;i < n;i++) {
			for(int j = 0;j < n; j++ ) {
				res[i][j] = arr[i][j] - arr1[i][j]; 
			}
		}
		for(int i = 0; i < n;i++) {
			for( int j = 0; j < n; j++) {
				System.out.println("The Elements at res[" + i + "][" + j +"] = " + res[i][j]);
			}
		}


	}

}
