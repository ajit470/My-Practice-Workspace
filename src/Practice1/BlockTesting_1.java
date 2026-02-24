package Practice1;

public class BlockTesting_1
{
  void meth1()
  {
	  System.out.println("Instance method");
  }
  static void meth2()
  {
	  System.out.println("Static method");
  }
  BlockTesting_1()
  {
	  System.out.println("Default constructor");
  }
  static
  {
	  System.out.println("static block-2");
  }
  {
	  System.out.println("Instance block-2");
  }
  public static void main(String[] args) 
  {
 	System.out.println("main() called");
 	new BlockTesting_1().meth1();
 	System.out.println("---------------------");
 	new BlockTesting_1().meth1();
 	System.out.println("-------------------");
 	new BlockTesting_1().meth1();
  }
}
