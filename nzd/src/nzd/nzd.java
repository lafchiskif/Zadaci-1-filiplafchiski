package nzd;
import java.util.Scanner;
public class nzd {
	public static void main(String[] args) {
	
	int n1,n2,n1prim,n2prim;
	Scanner tastatura = new Scanner(System.in);
	System.out.println("Vnesete broitel");
	n1=tastatura.nextInt();
	System.out.print("Vnesete imenitel");
	n2=tastatura.nextInt();
	n1prim=n1;
	n2prim=n2;
	
	while(n1!=n2) {
		if(n1>n2) {
			n1=n1-n2;
		}
		else {
			n2=n2-1;
		}
	}
	int nzd = n1;
	
	System.out.println("\n Nzd na broevite: e " + nzd);
	System.out.print("\n Skratenata dropka e " + n1prim/nzd+ "/" + n2prim/nzd);
	}

}
