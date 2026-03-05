package collection;

import java.util.HashSet;
import java.util.Set;

public class Nongeneric_Set_Methods {

	public static void main(String[] args) {
Set s=new HashSet();
s.add("Apple");
s.add("Orange");
s.add("Grapes");
System.out.println(s);
Set s1=new HashSet();
s1.add("Kiwi");
s1.add("Watermelon");
s1.add("Strawberry");
System.out.println(s1);
s.addAll(s1);
System.out.println(s);
s.contains("Apple");
System.out.println(s);
System.out.println(s.containsAll(s1));
System.out.println(s.isEmpty());
s.remove("Grapes");
System.out.println(s);
s.removeAll(s1);
System.out.println(s);
System.out.println(s.size());
s.clear();
System.out.println(s);

	
	
	
	

	}

}
