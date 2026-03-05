
public class Customexception {

	public static void main(String[] args) throws VotingException, AgeException {
		int n=16;
		if(n>18)
		{
			System.out.println("Eligible to vote ");
		}
		else
		{
			//System.out.println("Not eligible to vote");
			throw new AgeException("Not eligible to vote");
		}

	}

}
