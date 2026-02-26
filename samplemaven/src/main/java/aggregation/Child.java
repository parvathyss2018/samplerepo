package aggregation;

public class Child
{
	String city;
	String state;
	Parent ref;
	public Child (String city,String state,Parent ref )
	{
		this.city=city;
		this.state=state;
		this.ref=ref;
	}
public void print()
{
	System.out.println(ref.name);
	System.out.println(ref.rollno);
	System.out.println(ref.address);
	System.out.println(city);
	System.out.println(state);

}
	public static void main(String[] args) {
		Parent obj1=new Parent("Parvathy",20,"Varkala");
		Child obj=new Child("Trivandrum","Kerala",obj1);
		obj.print();
	}
}