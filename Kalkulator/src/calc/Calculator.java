package calc;
import java.util.Scanner;
public class Calculator {
public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	Scanner scan = new Scanner (System.in);
	
	System.out.println("Vnesi go prviot broj");
	double a = input.nextDouble();
	System.out.println("Vnesi ja posakuvanata operacija: ");
	String operacija = scan.nextLine();
	System.out.println("Vnesi go vtoriot broj:");
	double b = input.nextDouble();
	double c;
	double d;
	switch(operacija) {
	case"+":
	c=a+b;
	System.out.println(a+operacija+b+"="+c);
	break;
	case"-":
	c=a-b;
	System.out.println(a+operacija+b+"="+c);
	break;
	case"*":
	c=a*b;
	System.out.println(a+operacija+b+"="+c);
	break;
	case"/":
	c=a/b;
	System.out.println(a+operacija+b+"="+c);
	break;
	
	case"^2":
	c=a*a;
	d=b*b;
	System.out.println(a+operacija+"="+c+" "+b+operacija+"="+d);
	break;
	
	case"^3":
	c=a*a*a;
	d=b*b*b;
	System.out.println(a+operacija+"="+c+" "+b+operacija+"="+d);
	break;
	
	case "rad":
	double radi=3.1415926/180;
	c=a*radi;
	d=b*radi;
	System.out.println(a+"' vo "+operacija+"="+c+" "+b+"' vo "+operacija+"="+d);
	break;
	
	default:
		System.out.print("Proverete shto imate napisano");
		break;
	}



}
}
