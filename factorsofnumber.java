package sfgefr;

import java.util.Scanner;

public class factorsofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the factors ");
		int factor = sc.nextInt();
		System.out.println("factors of given are");
		for( int i = 1; i < factor + 1; i++) {
			
			if(factor % i == 0) {
				System.out.print(i + " ");
			}
		}
	}

}
