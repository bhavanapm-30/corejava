package Arrays;
import java.util.*;
public class Treeset {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(70);
		marks.add(80);
		marks.add(90);
		marks.add(98);
		marks.addFirst(69);
		marks.addLast(99);
	    marks.higher(70);
		marks.lower(90);
		System.out.println("total marks"+marks);
	}

}
