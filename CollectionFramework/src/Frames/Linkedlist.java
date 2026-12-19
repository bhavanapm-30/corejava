package Frames;
import java.util.*;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> play=new LinkedList<>();
		play.addFirst("Song1");
		play.add("song2");
		play.add("songs3");
		play.remove("songs");
		play.addFirst("song5");
		play.addLast("song1");
		System.out.println(play.get(1));
		System.out.println("song"+play);
		
		
		
	}

}
