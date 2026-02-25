package inheritance;

public class Hierarchialchild_B extends Hierarchialparent_A 
{
	public void childb()
	{
		System.out.println("to the child class B");
	}

	public static void main(String[] args) {
		
		Hierarchialchild_B obj =new Hierarchialchild_B();
		obj.parent();
		obj.childb();

	}

}
