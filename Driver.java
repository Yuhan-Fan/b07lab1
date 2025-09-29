import java.io.File;
import java.io.IOException;

public class Driver{
    public static void main(String [] args) throws IOException{
		Polynomial p = new Polynomial();
		double [] p1_coef = {3, -2, 5};
		int [] p1_expo = {0, 1, 3};
		double [] p2_coef = {5, 3, 7, -1};
		int [] p2_expo = {1, 0, 3, 2};
		Polynomial p1 = new Polynomial(p1_coef, p1_expo); //p1=3-2x+5x3
		Polynomial p2 = new Polynomial(p2_coef, p2_expo); //p2=3+5x-1x2+7x3
		Polynomial p_added = p1.add(p2);
		System.out.println("***Checking method: add\n");
		System.out.println("The result should be: [0, 1, 2, 3], [6, 3, -1, 12]\n"); //9+3x-1x2+12x3
		System.out.println("The result actually is: (The format and order do not matter.))\n");
		for (int i=0; i< p_added.coef.length; i++){
			System.out.println("coef:");
			System.out.println(Double.toString(p_added.coef[i]));
			System.out.println("expo:");
			System.out.println(Integer.toString(p_added.expo[i]));
			System.out.println("\n");
		}
		System.out.println("***Checking on method: evaluate, hasRoot\n");
		System.out.println("The result should be: 0, 3, true\n");
		System.out.println("The result actually is:\n");
		System.out.println(Double.toString(p1.evaluate(1)));
		System.out.println("\n");
		System.out.println(Double.toString(p2.evaluate(0)));
		System.out.println("\n");
		if (p1.hasRoot(1)){
			System.out.println("true");
		}
		System.out.println("***Checking on method: multiply\n");
		System.out.println("The result should be: [0, 1, 2, 3, 4, 5, 6], [6, 9, -13, 38, 11, -5, 35]\n");
		System.out.println("The result actually is: (The format and order do not matter.))\n");
		Polynomial p_multiplied = p2.multiply(p1);
		for (int i=0; i< p_multiplied.coef.length; i++){
			System.out.println("coef:");
			System.out.println(Double.toString(p_multiplied.coef[i]));
			System.out.println("expo:");
			System.out.println(Integer.toString(p_multiplied.expo[i]));
			System.out.println("\n");
		}
		System.out.println("***Checking on method related to file\n");
		File file = new File("C:\\Users\\13910\\b07lab1\\polynomial.txt");
		Polynomial p3 = new Polynomial(file);
		for (int i=0; i < p3.coef.length; i++){
			System.out.println("coef:");
			System.out.println(Double.toString(p3.coef[i]));
			System.out.println("expo:");
			System.out.println(Integer.toString(p3.expo[i]));
			System.out.println("\n");
		}
		p1.saveToFile("C:\\Users\\13910\\b07lab1\\out.txt");
	}
}