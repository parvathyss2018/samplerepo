package abstraction;

public class Abstractionchild extends Abstractionparent  {


	public static void main(String[] args) {
		Abstractionchild obj=new Abstractionchild();
		obj.display();
		obj.sum(50,50);
		
	}

	@Override
	public void sum(int a,int b) {
	
		int c=a+b;
		System.out.println(c);
		
	}

}
