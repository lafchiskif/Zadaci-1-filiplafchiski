package student;

public class StudentOOP {
	int id;
	String ime;
	StudentOOP (int i, String n){
		id = i;
		ime = n;
}
void display() {System.out.println (id + " " + ime);}
public static void main (String args[]) {
StudentOOP s1 = new StudentOOP (111 , "Petar");	
StudentOOP s2 = new StudentOOP (222, "Mark");
s1.display();
s2.display();


}
}