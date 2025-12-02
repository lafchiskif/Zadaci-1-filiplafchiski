package stepenii;
import java.util.Scanner;
public class Stepeni {
	public static void main(String[]args) {
		int f;
		int c;
		Scanner tastatura= new Scanner(System.in);
		
		System.out.print("Vnesi celsius: ");
		c = tastatura.nextInt();
		f = 9 * c/5 +32;
		
		System.out.print(c+ " celsius vo farenheit e "+ f);
		
		
	}
}
