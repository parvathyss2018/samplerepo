package collection;

import java.util.HashSet;
import java.util.Set;

public class Generic_Set_Methods {

	public static void main(String[] args) {
	Set<String> s=new HashSet<String>();
s.add("Apple");
s.add("Orange");
s.add("Grapes");
System.out.println(s);
Set<String>s1=new HashSet<String>();
s1.add("Watermelon");
s1.add("Kiwi");
s1.add("Strawberry");
System.out.println(s1);
s.addAll(s1);
System.out.println(s);
System.out.println(s.contains("Orange"));
System.out.println(s.contains("Pineapple"));
System.out.println(s.containsAll(s1));
System.out.println(s1.containsAll(s));
System.out.println(s.isEmpty());
s.remove("Grapes");
System.out.println(s);
s.removeAll(s1);
System.out.println(s);
System.out.println(s.size());
s1.clear();
System.out.println(s);
	}
}

