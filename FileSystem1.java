package sfgefr;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileSystem1 {
    public static void main(String[] args) {
        ArrayList<List<String>> array=new ArrayList();
        System.out.println("Enter the How many Student you have to enter");
        Scanner sc=new Scanner(System.in);
        int num1 = sc.nextInt();
        for(int i=0;i < num1;i++) {
        	System.out.println("enter the Id");
        	String id = sc.next();
        	System.out.println("Enter the Name");
        	String name=sc.next();
        	System.out.println("Enter the Address");
        	String address=sc.next();
        	List<String> list = new ArrayList();
        	list.add(id);
        	list.add(name);
        	list.add(address);
        	array.add(list);
        }
        System.out.println(array);
        try {
			FileWriter file=new FileWriter("/Users/itlab3mac13/Downloads/simple.txt");
			String str = "Id \t\t Name \t\t Address\n";
			file.write(str);
			file.write("======================================\n");
			for(List<String> student:array) {
				file.write(student.get(0)+"\t\t"+student.get(1)+"\t\t"+student.get(2)+"\n");
			}
			
			file.close();
		} catch (IOException e) {
		
			e.printStackTrace();
		}
    }
}
