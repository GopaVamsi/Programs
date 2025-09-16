package sfgefr;

public class quardaticEquation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double a = 10, b = 9000, c = 10;
		double discriment = b * b - (4 * a * c);
		
		if(discriment > 0) {
			double root1 = (- b + Math.sqrt(discriment)) / 2 * a ;
			double root2 = (- b - Math.sqrt(discriment)) / 2 * a ;
			System.out.println("root1 = %.2f" + root1 + "root2 = %.2f " + root2);
		}
		else if(discriment == 0) {
			double root = - b / 2 * a;
			System.out.println("root are = .%2f" + root);
		}
		else {
			double root1 = -b / (2 * a);
            double root2 = Math.sqrt(-discriment) / (2 * a);
            System.out.println("root1 =  %.2f+%.2fi " + root1 + "root2 = %.2f-%.2fi" + root2);
            
		}
		
	}

}
