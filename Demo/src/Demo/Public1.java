package Demo;

public class Public1 {
		String name;
		int age;
		String clg;
		Public1(String name ,int age , String clg){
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
		Public1 a=new Public1("Bhavana",20,"Svpp");
		a.display();
		Public1 a1=new Public1("padhu",20,"svpcet");
		a1.display();
	}
	}

