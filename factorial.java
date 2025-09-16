package sfgefr;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the factoraial");
		int fact = sc.nextInt();
		int result = 1;
		for(int i = 1;i  < fact+1; i++) {
			result = result * i;
		}
		System.out.println("Factorial of a number " + result);
		
		

	}

}
