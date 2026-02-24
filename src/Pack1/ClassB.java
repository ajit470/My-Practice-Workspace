package Pack1;

public class ClassB 
{
//	int meth1()
//	
//	{
//		System.out.println("meth1() called");
//		return 99;
//	}
//    public static void main(String[] args) 
//    {
//	  System.out.println("start");
//	  int x = 100;
//	  ClassB aobj = new ClassB();
//	  int data = aobj.meth1();
//	  System.out.println("x : "+x);
//	  System.out.println("data : "+data);
//	  System.out.println("end");
	
	//}
	
	int x = 10;
	static int y = 10;
	void meth1()
	{
		int x = 1000;
		int y = 2000;
		System.out.println("x :"+(new ClassB().x));
	}
	public static void main(String[] args) 
	{
	  ClassB b1 = new ClassB();	
	  b1.meth1();
	}
}
