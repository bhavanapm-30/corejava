package Inheritance;

class P{
	int a=10;
	void display() {
		System.out.println(a);
	}
}
class N extends P{
	int a=20;
	void display() {
		super.a=50;
		System.out.println(super.a);
		super.display();

	}
}


public class Superkeyword {
	public static void main(String[] args) {
		N ob=new N();
		ob.display();
		
	}
	

}
