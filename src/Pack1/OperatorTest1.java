package Pack1;

public class OperatorTest1 
{
  void meth1(int x, int y, int z)
  {
	  System.out.println("addition :"+(x+y+z));
	  new OperatorTest1().meth2(100,1);
  }
  void meth2(int x, int y)
  {
	  System.out.println("substraction :"+(x-y));
  }
   OperatorTest1()
  {
	   System.out.println("division :"+(10/2));
  }
   OperatorTest1(int x)
  {
	  System.out.println("multiplication :"+x*2);
	  
  }
  public static void main(String[] args) 
  {
	  new OperatorTest1(100).meth1(5, 10, 15);
  }
}
