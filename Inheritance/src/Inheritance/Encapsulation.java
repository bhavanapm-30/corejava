package Inheritance;

class Student{
	private String name;
	private int age;
	private int roll_no;
	Student (String name,int age,int roll_no){
		this.name=name;
		this.age=age;
		this.roll_no = roll_no;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}

	int getRoll_no() {
		return roll_no;
	}
}
public class Encapsulation {
	public static void main(String[] args) {
		Student s=new Student("Chandan",29,7);
		String f=s.getName();
		int a=s.getAge();
		int b=s.getRoll_no();
		System.out.println(f);
		System.out.println(a);
		System.out.println(b);
		
	}

}
