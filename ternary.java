package sfgefr;

import java.util.Scanner;

public class ternary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in); 
		System.out.println("enter a number");
		int num  = sc.nextInt();
		String str  = (num % 2 == 0)? "Given number is even ": "Given number is not a Even ";
		System.out.println(str);

	}

}
