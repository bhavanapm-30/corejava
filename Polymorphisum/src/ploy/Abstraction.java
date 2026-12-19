package ploy;


abstract class Animals{
	abstract void sound() ;
	void Eat() {
		System.out.println("Animal is eating");
	}
}
class Dogs extends Animals {
	@Override
	void sound() {
		System.out.println("Dogs barks");
	}
	void mouse() {
		System.out.println("mouses");
	}
}
class Cats extends Animals{
	@Override
	void sound() {
		System.out.println("Cats mewos");
	}
}
public class Abstraction {
	public static void main() {
	Dogs b=new Dogs();
	b.sound();
	b.Eat();
	b.mouse();
	Cats c=new Cats();
	c.sound();
	}
}
