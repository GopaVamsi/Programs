package sfgefr;

import java.util.Scanner;

public class decimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in); 
		System.out.println("enter a number");
		int num  = sc.nextInt();
		int num1 = num;
		String str = "";
		while(num != 0) {
			int res = num %2;
			str = Integer.toString(res)+str;
			num = num / 2;
		}
		System.out.println("Binary of "+ num1+" is : " + str);
		
	}

}
