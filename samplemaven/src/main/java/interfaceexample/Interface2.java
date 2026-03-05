package interfaceexample;

public class Interface2 implements Interface1  {

	public static void main(String[] args) {
		
		/*Interface2 obj=new Interface2();
		obj.sum();
		obj.sub();*/
		Interface1 obj= new Interface2();//reference creation
		obj.sum();
		obj.sub();
		
	}

	@Override
	public void sum() {
		int a=50;
		int b=50;
		int c=a+b;
		
		System.out.println(c);
	}

	@Override
	public void sub() {
		int a=100;
		int b=50;
		int c=a-b;
		System.out.println(c);
	}
	public void display()
	{
		System.out.println("Child class");
	}

}
