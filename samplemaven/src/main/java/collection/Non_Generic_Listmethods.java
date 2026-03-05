package collection; 
import java.util.ArrayList;
import java.util.List;

public class Non_Generic_Listmethods {

	public static void main(String[] args) {
		List l=new ArrayList();
		l.add("Red");
		l.add(5);
		l.add("Black");
		l.add(34.79f);
		System.out.println(l);
		System.out.println(l.get(2));
	l.set(1,"Orange");
	System.out.println(l);
	System.out.println(l.indexOf("Black"));
	System.out.println(l.lastIndexOf("Red"));
	l.remove("Black");
	System.out.println(l);
	System.out.println(l.contains("Blue"));
	System.out.println(l.isEmpty());
	System.out.println(l.size());


	}

}
