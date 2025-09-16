package sfgefr;

import java.util.Scanner;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter the Number");
		Scanner sc = new Scanner(System.in); 
		int num = sc.nextInt();
		int num1 = num;
		int res =0;
		while( num1 != 0) {
			int rev = num1 % 10;
			res = (res * 10) + rev;
			num1  = num1 / 10;
			
		}
		if( res == num ) {
			System.out.println("Given number is a palindrome");
			
		}
		else {
			System.out.println("Given number is not a palindrome" + res);
		}

	}

}
