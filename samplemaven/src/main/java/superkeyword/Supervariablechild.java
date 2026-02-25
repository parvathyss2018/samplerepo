package superkeyword;

public class Supervariablechild extends Supervariableparent {
	String colour="Red";
	public void print()
	{
		System.out.println(colour);
		System.out.println(super.colour);
	}

	public static void main(String[] args) {
		
		Supervariablechild obj=new Supervariablechild ();
		obj.print();

	}

}
