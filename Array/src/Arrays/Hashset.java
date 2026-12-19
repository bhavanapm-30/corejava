package Arrays;
import java.util.*;
public class Hashset {
	public static void main(String[] args) {
		LinkedList<String> name=new LinkedList<>();
		name.add("Chandan");
		name.add("priya");
		name.add("Rahul");
		System.out.println(name);
		name.remove("priya");
		System.out.println("Names"+name);
		for(String s:name) {
			System.out.println(s);
		}
	}

}
