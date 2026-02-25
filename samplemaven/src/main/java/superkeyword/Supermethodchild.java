package superkeyword;

public class Supermethodchild extends Supermethodparent{
	public void print()
	{
		System.out.println("Child class");
		super.display();
	}

	public static void main(String[] args) {
		
		Supermethodchild obj=new Supermethodchild();
		obj.print();

	}

}
