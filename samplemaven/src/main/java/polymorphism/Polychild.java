package polymorphism;

public class Polychild extends Polyparent {
	public void print(int a,int b)
	{
		int c=a-b;
		System.out.println(c);
		super.print(30, 30);
	}

	public static void main(String[] args) {
		
		Polychild obj=new Polychild();
		obj.print(50,30);
	}

}
