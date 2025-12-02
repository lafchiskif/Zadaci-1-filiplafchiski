package minimum;

public class Min {
static int Minimum(int x, int y){
	if(x<y) { 
	return x;
	}
	else
	return y;
}


public static void main(String []args) {
Min p = new Min();
	System.out.print("Pomaliot broj e: " + Minimum(10,5));
}




}