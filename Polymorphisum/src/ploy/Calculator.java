package ploy;

class Demo{
	void add(int a) {
		System.out.println(a);
	}
	void add(float a,float b) {
		System.out.println(a+b);
	}
	void add(String a, String b) {
		System.out.println(a+b);
	}
}

public class Calculator {
	public static void main(String[] args) {
		Demo ob=new Demo();
		ob.add(10);
		ob.add(10.9f,2.6f);
		ob.add("hi" ,"hello");
	}

}
