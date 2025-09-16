package sfgefr;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File file =new File("/Users/itlab3mac13/Downloads/simple.txt");
		
		try {
			Scanner sc=new Scanner(file);
			while(sc.hasNextLine()) {
				String str=sc.nextLine();
				System.out.println(str);
				
				
			}
			sc.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		

	}

}
