package sfgefr;

import java.util.Scanner;

public class armstrongNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in); 
		System.out.println("enter a number");
		int num  = sc.nextInt();
		int num1 = num;
		int num2 = num;
		int res = 0;
		int len = 0;
		while(num1 != 0) {
			num1 = num1 / 10;
			len++;
			
		}
		while(num2 != 0) {
			 int rev = num2 % 10;
			 res = (int) (Math.pow(rev, len) + res);
			 num2 = num2 / 10;
		}
		if (res == num) {
			System.out.println("given number is a armstrong");
		}
		else {
			System.out.println("Given number is not armstrong");
		}
	}

}
