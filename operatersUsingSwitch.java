package sfgefr;

import java.util.Scanner;

public class operatersUsingSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in); 
		System.out.println("enter a operaters");
		char op  = '*';
		switch(op) {
		case '+':{
			System.out.println("enter the first Number");
			int num1=sc.nextInt();
			System.out.println("enter the second Number");
			int num2=sc.nextInt();
			System.out.println(num1 + " + " +num2 + " = " + (num1 + num2));
			}
		case '-':{
			System.out.println("enter the first Number");
			int num1=sc.nextInt();
			System.out.println("enter the second Number");
			int num2=sc.nextInt();
			System.out.println(num1 -num2);
			}
		case '*':{
			System.out.println("enter the first Number");
			int num1=sc.nextInt();
			System.out.println("enter the second Number");
			int num2=sc.nextInt();
			System.out.println(num1 + " * " +num2 + " = " + (num1 * num2));
			}
		case '/':{
			System.out.println("enter the first Number");
			int num1=sc.nextInt();
			System.out.println("enter the second Number");
			int num2=sc.nextInt();
			System.out.println(num1 + " / " +num2 + " = " + (num1 / num2));
			}
		
		}

	}

}
