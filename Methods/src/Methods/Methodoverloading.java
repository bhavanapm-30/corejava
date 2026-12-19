package Methods;

public class Methodoverloading {
	static void dog() {
		System.out.println("hello");
	}
	static void dog(int a,float b) {
		System.out.println("hi");
	}
	static void dog(float a,int b) {
		System.out.println("Bye");
	}
	public static void main(String[] args) {
		dog();
		dog(10,60f);
		dog(10f,20);
	}

}
