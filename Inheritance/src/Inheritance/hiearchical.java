package Inheritance;

class Animal{
		void display() {
		System.out.println("animals");
	}
}
class Dog extends Animal{
	void show() {
		System.out.println("Dogs");
	}
	
}
class Cat extends Animal{
	void print() {
		System.out.println("Cats");
	}
}
public class hiearchical {
	public static void main(String[] args){
		Dog ob=new Dog();
		ob.display();
		ob.show();
		Cat ob1=new Cat();
		ob1.display();
		ob1.print();
	}

}
