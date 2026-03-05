package inheritance;

public class Multiplechild  implements multipleparent1,multipleparent2{

	public static void main(String[] args) {
		 Multiplechild obj=new  Multiplechild ();
		 obj.sum();
		 obj.sub();
		 obj.display();
		 
		

	}
	public void sum()
	{
		int a=100;
		int b=50;
		int c=a+b;
		System.out.println(c);
	}
	public void sub()
	{
		int a=200;
		int b=50;
		int c=a-b;
		System.out.println(c);
	}
public void display()
{
	System.out.println("The child class");
}
}
