package Inheritance;

 class M {
		void run() {
			System.out.println("running");
		}
}
	class H extends M{
	void stop() {
		System.out.println("stopped");
	}

}
	class V extends H{
		void dance() {
			System.out.println("dancing");
		}
	}
	
	public class Multiple{
		public static void main(String[] args) {
			V ob=new V();
			ob.run();
			ob.stop();
			ob.dance();
		}
	
	}

		
	


