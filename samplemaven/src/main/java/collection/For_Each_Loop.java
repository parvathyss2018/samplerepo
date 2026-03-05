package collection;

import java.util.HashSet;
import java.util.Set;

public class For_Each_Loop {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		for(int b:a)
		{
			System.out.println(b);
		}
Set<String>s=new HashSet<String>();
s.add("Apple");
s.add("Orange");
s.add("Strawberry");
for(String b:s)
{
	System.out.println(b);
}

	}

}
