package sfgefr;

public class primeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for( int i = 1; i  < 100; i++) {
			for(int j = 2; j < 100 / 2; j++) {
				if(i % j == 0) {
					break;
				}
				System.out.println("prime numbers are " + i);
				break;
			}
			
		}

	}

}
