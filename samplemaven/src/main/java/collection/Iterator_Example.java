package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Iterator_Example {

	public static void main(String[] args) {
		Set<String>s=new HashSet<String>();
		s.add("Red");
		s.add("Blue");
		s.add("Orange");
		s.add("Black");
		System.out.println(s);
		Iterator  it=s.iterator();//object creation
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
				
		it.remove();
		System.out.println(s);
	
		
	}

}
