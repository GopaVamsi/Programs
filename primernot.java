package sfgefr;

import java.util.Scanner;

public class primernot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in); 
		System.out.println("enter a number");
		int prime  = sc.nextInt();
		int flag = 1;
		for( int i = 2; i <= prime / 2; i++) {
			if(prime % i == 0) {
				System.out.println("Not a prime Number");
				flag = 0;
				break;
			}
		}
		if(flag == 1) {
			System.out.println("given number is prime");
		}
		

	}

}
