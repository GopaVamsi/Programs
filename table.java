package sfgefr;

import java.util.Scanner;

public class table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Scanner sc = new Scanner(System.in);
		//System.out.println("enter the number to generate a table");
		//int table = sc.nextInt();
		for( int table = 1; table < 21; table++) {
			System.out.println("table of "  + table);
			System.out.println();
			for(int i = 1;i < 11; i++  ) {
				
				System.out.println(table + " * "+ i + " = " + table * i  );
			}
			System.out.println();
			
			
		}
		
	}

}
