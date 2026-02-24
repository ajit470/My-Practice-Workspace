package Practice1;

public class BlockTesting_2 
{
  private void meth1()
  {
	  System.out.println("Outer class method ( meth1() )");
  }
  BlockTesting_2()
  {
	  System.out.println("Outer class constructor");
  }
  static
  {
	  System.out.println("Outer class static block");
  }
  {
	  System.out.println("Outer class Instance block");
  }
  class InnerClassA //Nested Inner Class
  {
	  void msg()
	  {
		  System.out.println("InnerClassA method");
		  meth1();
	  }
	  InnerClassA()
	  {
		  System.out.println("InnerClass Constructor");
	  }
	  {
		  System.out.println("Inner Class Instance Block");
	  }
  }
  public static void main(String[] args) 
  { 
	System.out.println("Outer class main()");
	BlockTesting_2.InnerClassA iobj = new BlockTesting_2().new InnerClassA();
	iobj.msg();         
  }
}
