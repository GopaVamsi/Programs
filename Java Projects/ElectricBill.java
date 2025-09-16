package sfgefr;

import java.util.Scanner;

public class ElectricBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double amount = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the old units");
		int oldUnits = sc.nextInt();
		System.out.println("Enter the present units");
		int curUnits = sc.nextInt();
		System.out.println("--------------------------");
		System.out.println("         TSSPCDL          ");
		System.out.println("      Electricity bill    ");
		System.out.println("      Bill Cum Notice     ");
		System.out.println("--------------------------");
		System.out.println("Area:Kachiguda  code: 1234");
		System.out.println("date:12/05/2025 time:12:00");
		System.out.println("--------------------------");
		System.out.println("HSC No:       123009933123");
		System.out.println("S.NO:         256374524336");
		System.out.println("Name: Vamsi  Bill No: 8934");
		System.out.println("Address:   SRV Boys Hostel");
		System.out.println("--------------------------");
		System.out.println("Present Units:       "+ curUnits);
		System.out.println("Old Units:          " + " "+ oldUnits );
		int totalUnits = (curUnits - oldUnits);
		System.out.println("Units Burn:          "  + totalUnits );
		if(totalUnits <= 100) {
			amount = totalUnits * 1.4;
		}
		else if(totalUnits >= 101 && totalUnits <= 250) {
			amount = totalUnits * 2.3;
		}
		else if(totalUnits >= 251 && totalUnits <= 500) {
			amount = totalUnits * 3.3;
		}
		else if(totalUnits > 500) {
			amount = totalUnits * 5.6;
		}
		System.out.println("--------------------------");
		System.out.println("Units Amount:       "+amount);
		double Energy = amount * 0.01;
		System.out.printf("Energy Charge:       %.2f\n", Energy);
		double fixed = amount * 0.02;
		System.out.printf("Fixed Charge:  %.2f\n           ",fixed);
		double gst = amount * 18 / 100; 
		System.out.printf("GST:        %.2f\n    " ,gst);
		System.out.printf("Total Amount:   %.2f\n    ",(Energy + fixed + gst + amount));
		System.out.println("--------------------------");
		System.out.println("Due Date:       29/05/2025");
		System.out.println("Get additional discount by \nusing the upi's");
		System.out.println("T & C applied ");
		System.out.println("--------------------------");
		
		
		
		
		
		
		
		
		
		
		

	}

}
