package Pack1;

public class StaticTest2 
{
   
	//static int = StaticTest2.meth1();
	static int i = 500;
	
	static int meth1()
	{
		System.out.println("meth1() called");
		return 100;
	}
	public static void main(String[] args) {
		System.out.println("main() called");
	}
	static 
	{
		System.out.println("static block called ");
	}
}
