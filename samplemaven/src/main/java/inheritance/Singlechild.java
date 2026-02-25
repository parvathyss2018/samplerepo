package inheritance;

public class Singlechild extends Singleparent
{
	public void child()
	{
		System.out.println("to the child class");
	}

	public static void main(String[] args) {
		
		 Singlechild obj=new  Singlechild();
		 obj.child();
		 obj.parent();

	}

}
