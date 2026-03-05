package collection;

import java.util.ArrayList;
import java.util.List;

public class Genericlistmethods {

	public static void main(String[] args) {
		List<String> l=new ArrayList<String>();
	l.add("Red");
	l.add("Blue");
	l.add("Black");
	l.add("Red");
	System.out.println(l);
	System.out.println(l.get(2));
	l.set(1,"Yellow");
	System.out.println(l);
	System.out.println(l.indexOf("Black"));
	System.out.println(l.lastIndexOf("Red"));
	l.remove(2);
	System.out.println(l);
	l.remove("Black");
	System.out.println(l);
	System.out.println(l.contains("Black"));
	System.out.println(l.isEmpty());
		System.out.println(l.size());
		
	}

}
