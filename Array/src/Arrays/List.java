package Arrays;
import java.util.*;
public class List {
	public static void main(String [] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Chandan");
		s.add("priay");
		s.add("archana");
		s.add("rohit");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		System.out.println(s.set(1, "Kiran"));
		System.out.println("Students"+s);
		s.remove("priya");
		System.out.println("Students"+s);
		System.out.println("size"+s.size());
		System.out.println("is chandan present"+s.contains("Chandan"));
		}

}
