
public class Throwexample {

	public static void main(String[] args) {
		int n=16;
		if(n>18)
		{
			System.out.println("Eligible to vote ");
		}
		else
		{
			//System.out.println("Not eligible to vote");
			throw new ArithmeticException("Not eligible to vote");
		}
	}

}
