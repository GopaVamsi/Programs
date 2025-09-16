package sfgefr;

import java.util.Scanner;

public class Menuprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("For creation of account \nEnter the you name");
		String name = sc.next();
		System.out.println("Enter the password");
		long pass = sc.nextLong();
		System.out.println("Enter the account number as you want");
		long account = sc.nextLong();
		double amount = 0;
		while(true) {
			System.out.println("1. withdraw \n2.deposit \n3.change pin \n4.show balance \n5. Exit ");
			System.out.println("Enter the operation to perform");
			int num = sc.nextInt();
			switch(num) {
			case 1:
				System.out.println("Enter the you password");
				long pass1 = sc.nextLong();
				
				if(pass == pass1) 
				{
					System.out.println("Enter the amount to withdraw");
					double amount1 = sc.nextDouble();
					if(amount <= 0 || amount<amount1) {
						
						System.out.println("insufficient balance enter the valid amount");
					}
					else {
						amount = amount - amount1;
						System.out.println("Your current balance is");
						System.out.println(amount);
						}
					}
				else {
					System.out.println("Enter the correct password");
				}
				break;
			case 2:
				System.out.println("Enter the you password");
				long pass2 = sc.nextLong();
				System.out.println("Enter the amount to deposit");
				double amount2 = sc.nextDouble();
				if(pass == pass2) {
					amount =  amount + amount2;
				}
				else {
					System.out.println("Enter the correct password");
				}
				break;
			case 3:
				System.out.println("Enter the you  current password");
				long pass3 = sc.nextLong();
				System.out.println("Enter the you  new password");
				long pass31 = sc.nextLong();
				if(pass3 == pass )
				{
					pass = pass31;
				}
				else {
					System.out.println("Enter the correct password");
				}
				break;
			case 4:
				System.out.println("Enter the you password");
				long pass4 = sc.nextLong();
				if (pass == pass4) {
					System.out.println(amount);
				}
				else {
					System.out.println("Enter the correct password");
				}
				break;
			case 5:
				System.exit(5);
				break;
				
			}
			
			
			
		}
	}

}
