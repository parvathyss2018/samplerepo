package inheritance;

public class Hierarchilachild_C extends Hierarchialparent_A 
{
public void childclassc()

{
System.out.println("and to the child class C");
}
	public static void main(String[] args) {
	Hierarchilachild_C obj= new Hierarchilachild_C ();
	obj.parent ();
	obj.childclassc();

	}

}
