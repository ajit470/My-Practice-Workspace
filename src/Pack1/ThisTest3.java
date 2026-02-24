package Pack1;

public class ThisTest3 
{
	 
	void meth1()
	{
		System.out.println("meth1() callled");
	}
	ThisTest3()
	{
		this(100);
		this.meth1();
		System.out.println("default constructor called");
	}
	ThisTest3(int x)
	{
		System.out.println("parameterised constructor :"+x);
	}
	public static void main(String[] args) 
	{
	  new ThisTest3();	
	}
}
