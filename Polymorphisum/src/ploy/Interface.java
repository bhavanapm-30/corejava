package ploy;

interface Rats{
	void sound();
	void eat();
}
class Rat implements Rats{
	public void sound() {
		System.out.println("Dogs barks");
	}
	public void eat() {
		System.out.println("rat eats biriyani");
	}
	void mouse() {
		System.out.println("mouses");
	}
}
public class Interface {
	public static void main(String[] args) {
		Rat d=new Rat();
		d.sound();
		d.eat();
		d.mouse();
	}

}
