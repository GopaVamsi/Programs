package sfgefr;

import java.util.Scanner;

public class Maxnmin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = new int[5];
		int max = 0;
		int min = 0;
		Scanner sc = new Scanner(System.in);
		for (int i = 0;i < 5;i++) {
			System.out.println("Enter the "+ i+" th elemnets");
			arr[i] = sc.nextInt();
		}
		for ( int i = 0;i < 5;i++) {
			System.out.println("The at"+"th postion "+arr[i]);
		}
		for (int i = 0; i < 4; i++ ) {
			if(arr[i]>arr[i+1]) {
				max = arr[i];
			}
			if(arr[i] < arr[i+1]) {
				min = arr[i];
			}
		}
		System.out.println("max =" + max + " min = " +min);

	}

}
