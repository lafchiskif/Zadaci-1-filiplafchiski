package kvadar;

public class Glavna {
	public static void main (String[] args) {
		kvadar kv = new kvadar();
		System.out.println("Volumen1 ----> " + kv.getVolumen());
		
		kvadar kv2 = new kvadar (2,2,2);
		System.out.print("Volumen2 ----> "+kv2.getVolumen());
	}
}
