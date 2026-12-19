package Demo;

public class Public {
		String name;
		Public(String name){
			this.name=name;
		}
		void display() {
			System.out.println(name);
		}
		public static void main(String[] args) {
			Public e=new Public("chandan");
			e.display();
			Public e1=new Public("priya");
			e1.display();
		}

	}


