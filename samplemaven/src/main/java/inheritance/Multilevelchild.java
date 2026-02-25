package inheritance;

public class Multilevelchild extends Multilevelparent
{
	public void child()
	{
		System.out.println("extends properties");
	}

	public static void main(String[] args) {
		

		Multilevelchild obj=new Multilevelchild ();
		obj.grandparent();
		obj.parent();
		obj.child();
	}

}
