package sfgefr;

import java.util.Scanner;

public class swapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the first number");
		int num1 = sc.nextInt();
		System.out.println("Ente the second Number");
		int num2 = sc.nextInt() ;
		num1 = num1 + num2;
		num2 = num1 - num2;
		num1 = num1 - num2;
		System.out.println("The numbers will be" + " num1 = " +num1 + " num2 = " + num2);
		
		
	}

}
