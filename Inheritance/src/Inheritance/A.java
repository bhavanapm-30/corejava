package Inheritance;

class C {
	void run() {
		System.out.println("running");
		}
}
	class B extends C{
	void stop() {
		System.out.println("stopped");
	}

}
	public class A{
		public static void main(String[] args) {
			B ob=new B();
			ob.run();
			ob.stop();
		}
		
	}
