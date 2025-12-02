package kamatnastapka;
import java.util.Scanner;

public class Kamata {
public static void main(String args[]) {
	
	double iznosKamata, kamatnaStapka, depozit;
	Scanner tastatura = new Scanner (System.in);
	
	System.out.println("Vnesi suma na depozit ");
	depozit = tastatura.nextDouble();
	
	System.out.println("Vnesi kamatna stapka ");
	kamatnaStapka = tastatura.nextDouble();

	iznosKamata= depozit*kamatnaStapka;
	depozit+=iznosKamata;

	System.out.println("Depozit po 1 god e " + depozit);
	System.out.println("Iznosot e " + iznosKamata);
}
}
