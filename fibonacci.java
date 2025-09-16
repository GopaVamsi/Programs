package sfgefr;

import java.util.Scanner;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int a = 0,b = 1,c;
		System.out.println("Enter the number");
		int fib = sc.nextInt();
		System.out .print("fibonacci series is" + a +" "+ b);
		for(int i = 2; i  < fib; i++) {
			c = a + b;
			a=b;
			b=c;
			System.out.print( " " + c + "  ");
			
		}

	}

}
