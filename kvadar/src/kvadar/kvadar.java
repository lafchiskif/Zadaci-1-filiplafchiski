package kvadar;

public class kvadar {
int dolzina;
int visina;
int sirina;

public int getVolumen() {
	return (dolzina*visina*sirina);	
}

kvadar(){
	dolzina = 2;
	visina = 3;
	sirina = 4;
}
kvadar(int d, int v, int s){
	dolzina = d;
	visina = v;
	sirina = s;
}

}
	