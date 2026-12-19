package Informations;

public class Informations {
	String name;
	int age;
	String clg;
	Informations(String name ,int age , String clg){
	this.name=name;
	this.age=age;
	this.clg=clg;

} 
void display(){
	System.out.println(name);
	System.out.println(age);
	System.out.println(clg);
	}
public static void main() {
	Informations a=new Informations("Bhavana",20,"Svpp");
	a.display();
	Informations a1=new Informations("padhu",20,"svpcet");
	a1.display();
}
}