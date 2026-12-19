package Arrays;
import java.util.*;
public class Practice {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> b=new LinkedHashMap<>();
		b.put(1,"Bhavana");
		b.put(2,"valar");
		b.put(3,"amara");
		b.put(4,"mohan");
		b.put(5,"Simba");
		b.put(6,"priya");
		System.out.println(b.containsKey(5));
		System.out.println(b.containsValue("Bhavana"));
		System.out.println(b.size());
		b.remove(6);
		System.out.println(b);
		System.out.println(b.size());
		System.out.println(b.replace(2,"Valarmathi"));
		System.out.println(b);
		System.out.println(b.get(7));
		b.clear();
		System.out.println(b);
		
	}

}
